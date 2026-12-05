/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.controller;

/**
 *
 * @author Jalina Sandaru
 */
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lk.ijse.dto.BranchDto;
import lk.ijse.dto.CustomerDto;
import lk.ijse.dto.EquipmentDto;
import lk.ijse.dto.RentalDto;
import lk.ijse.entity.BranchEntity;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.BranchService;
import lk.ijse.service.custom.CustomerService;
import lk.ijse.service.custom.EquipmentService;
import lk.ijse.service.custom.RentalService;
import lk.ijse.util.ValidationUtil;

// import java.sql.Date;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class RentalDetailsFormController {
    private RentalService rentalService = (RentalService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.RENTAL);
    private BranchService branchService = (BranchService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.BRANCH);
    private CustomerService customerService = (CustomerService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.CUSTOMER);
    private EquipmentService equipmentService = (EquipmentService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.EQUIPMENT);

    @FXML
    private DatePicker EndDate;

    @FXML
    private ComboBox<String> amountComboBox;

    @FXML
    private ComboBox<BranchEntity> branchComboBox;

    @FXML
    private Button clearBtn;

    @FXML
    private ComboBox<String> customerComboBox;

    @FXML
    private Button saveBtn;

    @FXML
    private DatePicker startDate;

    @FXML
    private TextField txtAmount;

    @FXML
    private TextField txtEquipmentCode;

    @FXML
    private TextField txtId;

    @FXML
    public void initialize() {
        loadBranches();
        loadCustomers();
        loadPaymentStatus();
        // Load available equipment codes when branch is selected
        branchComboBox.setOnAction(e -> loadAvailableEquipmentCodes());
    }

    private void loadBranches() {
        try {
            ObservableList<BranchEntity> branchList = FXCollections.observableArrayList();
            for (BranchDto branch : branchService.getAllBranches()) {
                branchList.add(new BranchEntity(branch.getId(), branch.getName(), branch.getAddress(), branch.getContact(), branch.getStatus()));
            }
            branchComboBox.setItems(branchList);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadCustomers() {
        try {
            ObservableList<String> customerIds = FXCollections.observableArrayList();
            for (CustomerDto customer : customerService.getAllCustomers()) {
                customerIds.add(customer.getId());
            }
            customerComboBox.setItems(customerIds);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadPaymentStatus() {
        ObservableList<String> paymentStatuses = FXCollections.observableArrayList(
            "Pending", "Paid", "Partial"
        );
        amountComboBox.setItems(paymentStatuses);
        amountComboBox.setValue("Pending");
    }

    private void loadAvailableEquipmentCodes() {
        try {
            BranchEntity selectedBranch = branchComboBox.getValue();
            if (selectedBranch == null) {
                return;
            }
            String branchId = selectedBranch.getId();

            // Get all available equipment for the selected branch
            ObservableList<String> equipmentCodes = FXCollections.observableArrayList();
            for (EquipmentDto equipment : equipmentService.getAllEquipment()) {
                if (equipment.getBranch().equals(branchId) && "Available".equals(equipment.getStatus())) {
                    equipmentCodes.add(equipment.getCode() + " (" + equipment.getId() + ")");
                }
            }
            // Note: Since txtEquipmentCode is a TextField, we'll let user enter it manually
            // but we could show available codes in a tooltip or separate label
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void branchOnAction(ActionEvent event) {
        loadAvailableEquipmentCodes();
    }

    @FXML
    void categoryOnAction(ActionEvent event) {
        // This is triggered from customerComboBox in FXML, but we can ignore it or repurpose
    }

    @FXML
    void clearOnAction(ActionEvent event) {
        txtId.clear();
        txtEquipmentCode.clear();
        customerComboBox.getSelectionModel().clearSelection();
        branchComboBox.getSelectionModel().clearSelection();
        startDate.setValue(null);
        EndDate.setValue(null);
        txtAmount.clear();
        amountComboBox.setValue("Pending");
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        try {
            // Validation
            String rentalId = txtId.getText().trim();
            String equipmentCode = txtEquipmentCode.getText().trim();
            String customerId = customerComboBox.getValue();
            BranchEntity selectedBranch = branchComboBox.getValue();
            String branchId = selectedBranch != null ? selectedBranch.getId() : null;
            LocalDate start = startDate.getValue();
            LocalDate end = EndDate.getValue();
            String amountStr = txtAmount.getText().trim();
            String paymentStatus = amountComboBox.getValue();

            String validationError = null;
            if (!ValidationUtil.validateId(rentalId)) {
                validationError = ValidationUtil.getValidationErrorMessage("Rental ID", rentalId);
            } else if (equipmentCode.isEmpty()) {
                validationError = "Equipment code cannot be empty!";
            } else if (customerId == null || customerId.isEmpty()) {
                validationError = "Please select a customer!";
            } else if (branchId == null || branchId.isEmpty()) {
                validationError = "Please select a branch!";
            } else if (start == null) {
                validationError = "Please select start date!";
            } else if (end == null) {
                validationError = "Please select end date!";
            } else if (end.isBefore(start)) {
                validationError = "End date must be after start date!";
            } else if (amountStr.isEmpty()) {
                validationError = "Rental amount cannot be empty!";
            } else if (paymentStatus == null || paymentStatus.isEmpty()) {
                validationError = "Please select payment status!";
            }

            if (validationError != null) {
                new Alert(Alert.AlertType.ERROR, validationError).show();
                return;
            }

            // Find equipment by code
            EquipmentDto equipment = null;
            String equipmentCodeToMatch = equipmentCode.split(" ")[0]; // Handle format "CODE (ID)"
            for (EquipmentDto eq : equipmentService.getAllEquipment()) {
                if (eq.getCode().equals(equipmentCodeToMatch)) {
                    equipment = eq;
                    break;
                }
            }

            if (equipment == null) {
                new Alert(Alert.AlertType.ERROR, "Equipment with code '" + equipmentCode + "' not found!").show();
                return;
            }

            if (!"Available".equals(equipment.getStatus())) {
                new Alert(Alert.AlertType.ERROR, "Equipment is not available for rental!").show();
                return;
            }

            if (!equipment.getBranch().equals(branchId)) {
                new Alert(Alert.AlertType.ERROR, "Equipment does not belong to selected branch!").show();
                return;
            }

            try {
                double rentalAmount = Double.parseDouble(amountStr);
                long days = ChronoUnit.DAYS.between(start, end) + 1;
                
                // Calculate final amount (rental amount * days)
                double finalAmount = rentalAmount * days;

                RentalDto dto = new RentalDto(
                    rentalId,
                    equipment.getId(),
                    customerId,
                    branchId,
                    start,
                    end,
                    rentalAmount,
                    finalAmount,
                    "Active",
                    paymentStatus,
                    "",
                    "",
                    ""
                );

                rentalService.createRental(dto);
                new Alert(Alert.AlertType.INFORMATION, "Rental created successfully!").show();

                Stage stage = (Stage) saveBtn.getScene().getWindow();
                stage.close();
            } catch (NumberFormatException e) {
                new Alert(Alert.AlertType.ERROR, "Invalid amount format!").show();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }
}
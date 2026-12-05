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
import lk.ijse.dto.CategoryDto;
import lk.ijse.dto.CustomerDto;
import lk.ijse.dto.EquipmentDto;
import lk.ijse.dto.ReservationDto;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.BranchService;
import lk.ijse.service.custom.CategoryService;
import lk.ijse.service.custom.CustomerService;
import lk.ijse.service.custom.EquipmentService;
import lk.ijse.service.custom.ReservationService;
import lk.ijse.util.ValidationUtil;

// import java.sql.Date;
import java.time.LocalDate;

public class ReservationDetailsFormController {
    private ReservationService reservationService = (ReservationService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.RESERVATION);
    private BranchService branchService = (BranchService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.BRANCH);
    private CategoryService categoryService = (CategoryService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.CATEGORY);
    private CustomerService customerService = (CustomerService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.CUSTOMER);
    private EquipmentService equipmentService = (EquipmentService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.EQUIPMENT);

    @FXML
    private ComboBox<String> branchComboBox;

    @FXML
    private ComboBox<String> categoryComboBox;

    @FXML
    private Button clearBtn;

    @FXML
    private Button createBtn;

    @FXML
    private DatePicker endDate;

    @FXML
    private ComboBox<String> equipmentComboBox;

    @FXML
    private ComboBox<String> customerComboBox;

    @FXML
    private DatePicker startDate;

    @FXML
    private TextField txtId;

    @FXML
    public void initialize() {
        loadBranches();
        loadCategories();
        loadCustomers();
        categoryComboBox.setOnAction(e -> loadEquipment());
    }

    private void loadBranches() {
        try {
            ObservableList<String> branchIds = FXCollections.observableArrayList();
            for (BranchDto branch : branchService.getAllBranches()) {
                branchIds.add(branch.getId());
            }
            branchComboBox.setItems(branchIds);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadCategories() {
        try {
            ObservableList<String> categoryIds = FXCollections.observableArrayList();
            for (CategoryDto category : categoryService.getAllCategories()) {
                categoryIds.add(category.getId());
            }
            categoryComboBox.setItems(categoryIds);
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

    private void loadEquipment() {
        try {
            String categoryId = categoryComboBox.getValue();
            String branchId = branchComboBox.getValue();
            
            if (categoryId == null || branchId == null) {
                equipmentComboBox.getItems().clear();
                return;
            }

            ObservableList<String> equipmentIds = FXCollections.observableArrayList();
            for (EquipmentDto equipment : equipmentService.getAllEquipment()) {
                if (equipment.getCategory().equals(categoryId) && 
                    equipment.getBranch().equals(branchId) &&
                    "Available".equals(equipment.getStatus())) {
                    equipmentIds.add(equipment.getId());
                }
            }
            equipmentComboBox.setItems(equipmentIds);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void branchOnAction(ActionEvent event) {
        loadEquipment();
    }

    @FXML
    void categoryOnAction(ActionEvent event) {
        loadEquipment();
    }

    @FXML
    void clearOnAction(ActionEvent event) {
        txtId.clear();
        branchComboBox.getSelectionModel().clearSelection();
        categoryComboBox.getSelectionModel().clearSelection();
        customerComboBox.getSelectionModel().clearSelection();
        equipmentComboBox.getSelectionModel().clearSelection();
        startDate.setValue(null);
        endDate.setValue(null);
    }

    @FXML
    void createOnAction(ActionEvent event) {
        try {
            // Validation
            String id = txtId.getText().trim();
            String branchId = branchComboBox.getValue();
            String categoryId = categoryComboBox.getValue();
            String customerId = customerComboBox.getValue();
            String equipmentId = equipmentComboBox.getValue();
            LocalDate start = startDate.getValue();
            LocalDate end = endDate.getValue();

            String validationError = null;
            if (!ValidationUtil.validateId(id)) {
                validationError = ValidationUtil.getValidationErrorMessage("Reservation ID", id);
            } else if (branchId == null || branchId.isEmpty()) {
                validationError = "Please select a branch!";
            } else if (categoryId == null || categoryId.isEmpty()) {
                validationError = "Please select a category!";
            } else if (customerId == null || customerId.isEmpty()) {
                validationError = "Please select a customer!";
            } else if (equipmentId == null || equipmentId.isEmpty()) {
                validationError = "Please select equipment!";
            } else if (start == null) {
                validationError = "Please select start date!";
            } else if (end == null) {
                validationError = "Please select end date!";
            } else if (end.isBefore(start)) {
                validationError = "End date must be after start date!";
            }

            if (validationError != null) {
                new Alert(Alert.AlertType.ERROR, validationError).show();
                return;
            }

            ReservationDto dto = new ReservationDto(
                    id, equipmentId, customerId, branchId,
                    start, end, "Active", "Admin", "", ""
            );

            reservationService.createReservation(dto);
            new Alert(Alert.AlertType.INFORMATION, "Reservation created successfully!").show();

            Stage stage = (Stage) createBtn.getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    @FXML
    void equipmentOnAction(ActionEvent event) {
        // Handle equipment selection if needed
    }
}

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
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lk.ijse.dto.BranchDto;
import lk.ijse.dto.CategoryDto;
import lk.ijse.dto.EquipmentDto;
import lk.ijse.entity.BranchEntity;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.BranchService;
import lk.ijse.service.custom.CategoryService;
import lk.ijse.service.custom.EquipmentService;
import lk.ijse.util.ValidationUtil;

public class EquipmentDetailsFormController {

    private EquipmentService equipmentService = (EquipmentService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.EQUIPMENT);
    private BranchService branchService = (BranchService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.BRANCH);
    private CategoryService categoryService = (CategoryService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.CATEGORY);
    private boolean editMode = false;

    @FXML
    private ComboBox<BranchEntity> branchComboBox;

    @FXML
    private ComboBox<String> categoryComboBox;

    @FXML
    private Button clearBtn;

    @FXML
    private Button saveBtn;

    @FXML
    private TextField txtCode;

    @FXML
    private TextField txtDailyPrice;

    @FXML
    private TextField txtDeposit;

    @FXML
    private TextField txtId;

    @FXML
    private TextField txtModel;

    @FXML
    private TextField txtBrand;

    @FXML
    private TextField txtYear;

    @FXML
    public void initialize() {
        loadBranches();
        loadCategories();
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

    @FXML
    void branchOnAction(ActionEvent event) {
        // Handle branch selection if needed
    }

    @FXML
    void categoryOnAction(ActionEvent event) {
        // Handle category selection if needed
    }

    @FXML
    void clearOnAction(ActionEvent event) {
        txtId.clear();
        txtCode.clear();
        categoryComboBox.getSelectionModel().clearSelection();
        branchComboBox.getSelectionModel().clearSelection();
        txtBrand.clear();
        txtModel.clear();
        txtYear.clear();
        txtDailyPrice.clear();
        txtDeposit.clear();
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        try {
            // Validation
            String id = txtId.getText().trim();
            String code = txtCode.getText().trim();
            String category = categoryComboBox.getValue();
            BranchEntity selectedBranch = branchComboBox.getValue();
            String branch = selectedBranch != null ? selectedBranch.getId() : null;
            String brand = txtBrand.getText().trim();
            String model = txtModel.getText().trim();
            String yearStr = txtYear.getText().trim();
            String dailyPriceStr = txtDailyPrice.getText().trim();
            String depositStr = txtDeposit.getText().trim();

            String validationError = null;
            if (!editMode && !ValidationUtil.validateId(id)) {
                validationError = ValidationUtil.getValidationErrorMessage("Equipment ID", id);
            } else if (code.isEmpty()) {
                validationError = "Equipment code cannot be empty!";
            } else if (category == null || category.isEmpty()) {
                validationError = "Please select a category!";
            } else if (branch == null || branch.isEmpty()) {
                validationError = "Please select a branch!";
            } else if (brand.isEmpty()) {
                validationError = "Brand cannot be empty!";
            } else if (model.isEmpty()) {
                validationError = "Model cannot be empty!";
            }

            if (validationError != null) {
                new Alert(Alert.AlertType.ERROR, validationError).show();
                return;
            }

            try {
                int year = Integer.parseInt(yearStr);
                double dailyPrice = Double.parseDouble(dailyPriceStr);
                double deposit = Double.parseDouble(depositStr);

                BranchEntity branchEntity = branchComboBox.getValue();
                EquipmentDto dto = new EquipmentDto(
                        id, code, brand, model, year, "Available",
                        dailyPrice, deposit, category, branch
                );

                if (editMode) {
                    equipmentService.updateEquipment(dto);
                    new Alert(Alert.AlertType.INFORMATION, "Equipment updated successfully!").show();
                } else {
                    equipmentService.addEquipment(dto);
                    new Alert(Alert.AlertType.INFORMATION, "Equipment added successfully!").show();
                }

                Stage stage = (Stage) saveBtn.getScene().getWindow();
                stage.close();
            } catch (NumberFormatException e) {
                new Alert(Alert.AlertType.ERROR, "Invalid number format for Year, Daily Price, or Deposit!").show();
            }
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    public void setEquipment(EquipmentDto dto) {
        if (dto == null) {
            return;
        }
        this.editMode = true;
        txtId.setText(dto.getId());
        txtId.setDisable(true);
        txtCode.setText(dto.getCode());
        categoryComboBox.setValue(dto.getCategory());
        // Find and set the branch entity
        for (BranchEntity branch : branchComboBox.getItems()) {
            if (branch.getId().equals(dto.getBranch())) {
                branchComboBox.setValue(branch);
                break;
            }
        }
        txtBrand.setText(dto.getBrand());
        txtModel.setText(dto.getModel());
        txtYear.setText(String.valueOf(dto.getYear()));
        txtDailyPrice.setText(String.valueOf(dto.getDailyPrice()));
        txtDeposit.setText(String.valueOf(dto.getDeposit()));
    }
}

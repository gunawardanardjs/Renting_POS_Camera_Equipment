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
import lk.ijse.dto.CustomerDto;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.CustomerService;
import lk.ijse.util.ValidationUtil;

public class CustomerDetailsFormController {
    private CustomerService customerService = (CustomerService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.CUSTOMER);
    private boolean editMode = false;

    @FXML
    private Button clearBtn;
    @FXML
    private ComboBox<String> membershipComboBox;
    @FXML
    private Button saveBtn;
    @FXML
    private TextField txtAddress;
    @FXML
    private TextField txtCode;
    @FXML
    private TextField txtContact;
    @FXML
    private TextField txtEmail;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtNic;

    @FXML
    public void initialize() {
        loadMembershipLevels();
    }

    private void loadMembershipLevels() {
        ObservableList<String> membershipLevels = FXCollections.observableArrayList(
            "Standard", "Premium", "Gold", "Platinum"
        );
        membershipComboBox.setItems(membershipLevels);
        membershipComboBox.setValue("Standard");
    }

    @FXML
    void clearOnAction(ActionEvent event) {
        txtCode.clear();
        txtName.clear();
        txtNic.clear();
        txtContact.clear();
        txtEmail.clear();
        txtAddress.clear();
        membershipComboBox.setValue("Standard");
    }

    @FXML
    void membershipOnAction(ActionEvent event) {
        // Handle membership selection if needed
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        try {
            // Validation
            String id = txtCode.getText().trim();
            String name = txtName.getText().trim();
            String nic = txtNic.getText().trim();
            String contact = txtContact.getText().trim();
            String email = txtEmail.getText().trim();
            String address = txtAddress.getText().trim();

            String validationError = null;
            if (!editMode && !ValidationUtil.validateId(id)) {
                validationError = ValidationUtil.getValidationErrorMessage("Customer ID", id);
            } else if (name.isEmpty()) {
                validationError = "Name cannot be empty!";
            } else if (!nic.isEmpty() && !ValidationUtil.validateNIC(nic)) {
                validationError = ValidationUtil.getValidationErrorMessage("NIC", nic);
            } else if (!ValidationUtil.validatePhone(contact)) {
                validationError = ValidationUtil.getValidationErrorMessage("Phone", contact);
            } else if (!ValidationUtil.validateEmail(email)) {
                validationError = ValidationUtil.getValidationErrorMessage("Email", email);
            } else if (address.isEmpty()) {
                validationError = "Address cannot be empty!";
            }

            if (validationError != null) {
                new Alert(Alert.AlertType.ERROR, validationError).show();
                return;
            }

            CustomerDto dto = new CustomerDto(
                    id, name, nic, address, contact, email, "Active", "Standard");

            if (editMode) {
                customerService.updateCustomer(dto);
                new Alert(Alert.AlertType.INFORMATION, "Customer updated successfully!").show();
            } else {
                customerService.addCustomer(dto);
                new Alert(Alert.AlertType.INFORMATION, "Customer added successfully!").show();
            }

            Stage stage = (Stage) saveBtn.getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Error: " + e.getMessage()).show();
            e.printStackTrace();
        }
    }

    public void setCustomer(CustomerDto dto) {
        if (dto == null)
            return;
        this.editMode = true;
        txtCode.setText(dto.getId());
        txtCode.setDisable(true);
        txtName.setText(dto.getName());
        txtNic.setText(dto.getNic() != null ? dto.getNic() : "");
        txtContact.setText(dto.getPhone());
        txtEmail.setText(dto.getEmail());
        txtAddress.setText(dto.getAddress());
        if (dto.getMembershipLevel() != null) {
            membershipComboBox.setValue(dto.getMembershipLevel());
        }
    }
}
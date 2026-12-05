/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.controller;

/**
 *
 * @author Jalina Sandaru
 */
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lk.ijse.dto.BranchDto;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.BranchService;

public class BranchDetailsFormController {

    @FXML
    private TextField txtCode;

    @FXML
    private TextField txtName;

    @FXML
    private TextField txtAddress;

    @FXML
    private TextField txtContactNo;

    @FXML
    private Button clearBtn;

    @FXML
    private Button saveBtn;

    private BranchService branchService = (BranchService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.BRANCH);
    private boolean editMode = false;
    @SuppressWarnings("unused")
    private String originalId = null;

    @FXML
    void clearOnAction(ActionEvent event) {
        txtCode.clear();
        txtName.clear();
        txtAddress.clear();
        txtContactNo.clear();
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        try {
            BranchDto dto = new BranchDto(
                    txtCode.getText().trim(),
                    txtName.getText().trim(),
                    txtAddress.getText().trim(),
                    txtContactNo.getText().trim(),
                    "Active"
            );
            if (editMode) {
                branchService.updateBranch(dto);
            } else {
                branchService.addBranch(dto);
            }
            // close window - BranchController will refresh the table when this window closes
            Stage stage = (Stage) saveBtn.getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setBranch(BranchDto dto) {
        if (dto == null) return;
        this.editMode = true;
        this.originalId = dto.getId();
        txtCode.setText(dto.getId());
        txtName.setText(dto.getName());
        txtAddress.setText(dto.getAddress());
        txtContactNo.setText(dto.getContact());
    }

}
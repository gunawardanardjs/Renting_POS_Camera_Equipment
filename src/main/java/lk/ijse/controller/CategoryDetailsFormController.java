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
import lk.ijse.dto.CategoryDto;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.CategoryService;

public class CategoryDetailsFormController {
    private CategoryService categoryService = (CategoryService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.CATEGORY);
    private boolean editMode = false;

    @FXML
    private Button clearBtn;
    @FXML
    private Button saveBtn;
    @FXML
    private TextField txtBasePriceFactor;
    @FXML
    private TextField txtCode;
    @FXML
    private TextField txtDescription;
    @FXML
    private TextField txtLateFeePerDay;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtWeekendMultiplier;

    @FXML
    void clearOnAction(ActionEvent event) {
        txtCode.clear();
        txtName.clear();
        txtDescription.clear();
        txtBasePriceFactor.clear();
        txtWeekendMultiplier.clear();
        txtLateFeePerDay.clear();
    }

    @FXML
    void saveOnAction(ActionEvent event) {
        try {
            CategoryDto dto = new CategoryDto(
                    txtCode.getText().trim(),
                    txtName.getText().trim(),
                    txtDescription.getText().trim(),
                    Double.parseDouble(txtBasePriceFactor.getText()),
                    Double.parseDouble(txtWeekendMultiplier.getText()),
                    Double.parseDouble(txtLateFeePerDay.getText()),
                    "Active");

            if (editMode) {
                categoryService.updateCategory(dto);
            } else {
                categoryService.addCategory(dto);
            }

            Stage stage = (Stage) saveBtn.getScene().getWindow();
            stage.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setCategory(CategoryDto dto) {
        if (dto == null)
            return;
        this.editMode = true;
        txtCode.setText(dto.getId());
        txtCode.setDisable(true);
        txtName.setText(dto.getName());
        txtDescription.setText(dto.getDescription());
        txtBasePriceFactor.setText(String.valueOf(dto.getBasePriceFactor()));
        txtWeekendMultiplier.setText(String.valueOf(dto.getWeekendMultiplier()));
        txtLateFeePerDay.setText(String.valueOf(dto.getLateFeePerDay()));
    }
}
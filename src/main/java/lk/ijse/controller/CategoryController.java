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
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import lk.ijse.dto.CategoryDto;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.CategoryService;

public class CategoryController {
    private CategoryService categoryService = (CategoryService) ServiceFactory.getInstance()
            .getService(ServiceFactory.ServiceType.CATEGORY);

    @FXML
    private TableColumn<CategoryDto, Double> basePriceFactor;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnDelete;
    @FXML
    private Button btnEdit;
    @FXML
    private Button btnRefresh;
    @FXML
    private TableColumn<CategoryDto, String> description;
    @FXML
    private TableColumn<CategoryDto, String> id;
    @FXML
    private TableColumn<CategoryDto, Double> lateFeePerDay;
    @FXML
    private TableColumn<CategoryDto, String> name;
    @FXML
    private TableColumn<CategoryDto, String> status;
    @FXML
    private TableView<CategoryDto> tblCategory;
    @FXML
    private TableColumn<CategoryDto, Double> weekendMultiplier;

    @FXML
    void addOnAction(ActionEvent event) {
        navigationToCategoryDetailsForm();
    }

    private void navigationToCategoryDetailsForm() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/categoryDetails.fxml"));
        try {
            Stage stage = new Stage();
            stage.setScene(new javafx.scene.Scene(loader.load()));
            stage.setTitle("Category Details");
            stage.showAndWait();
            initialize();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void deleteOnAction(ActionEvent event) {
        CategoryDto selected = tblCategory.getSelectionModel().getSelectedItem();
        if (selected == null)
            return;
        try {
            categoryService.deleteCategory(selected.getId());
            refreshOnAction(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void editOnAction(ActionEvent event) {
        CategoryDto selected = tblCategory.getSelectionModel().getSelectedItem();
        if (selected == null)
            return;
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/categoryDetails.fxml"));
        try {
            Stage stage = new Stage();
            stage.setScene(new javafx.scene.Scene(loader.load()));
            CategoryDetailsFormController ctrl = loader.getController();
            ctrl.setCategory(selected);
            stage.setTitle("Edit Category");
            stage.showAndWait();
            initialize();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void refreshOnAction(ActionEvent event) {
        loadCategories();
    }

    @FXML
    void tableClickOnAction(MouseEvent event) {
    }

    @FXML
    public void initialize() {
        id.setCellValueFactory(new PropertyValueFactory<>("id"));
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        description.setCellValueFactory(new PropertyValueFactory<>("description"));
        basePriceFactor.setCellValueFactory(new PropertyValueFactory<>("basePriceFactor"));
        weekendMultiplier.setCellValueFactory(new PropertyValueFactory<>("weekendMultiplier"));
        lateFeePerDay.setCellValueFactory(new PropertyValueFactory<>("lateFeePerDay"));
        status.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadCategories();
    }

    private void loadCategories() {
        try {
            tblCategory.getItems().clear();
            tblCategory.getItems().addAll(categoryService.getAllCategories());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
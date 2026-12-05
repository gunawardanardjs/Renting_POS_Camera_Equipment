/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.controller;

/**
 *
 * @author Jalina Sandaru
 */

import java.io.IOException;
import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.TextFieldTableCell;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import lk.ijse.dto.EquipmentDto;
import lk.ijse.dto.tm.EquipmentTM;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.EquipmentService;

public class EquipmentController {
    private static EquipmentService equipmentService = (EquipmentService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.EQUIPMENT);

    @FXML
    private TableColumn<EquipmentTM, String> branch;

    @FXML
    private TableColumn<EquipmentTM, String> brand;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnEdit;

    @FXML
    private Button btnRefresh;

    @FXML
    private TableColumn<EquipmentTM, String> category;

    @FXML
    private TableColumn<EquipmentTM, String> code;

    @FXML
    private TableColumn<EquipmentTM, Double> dailyPrice;

    @FXML
    private TableColumn<EquipmentTM, Double> deposit;

    @FXML
    private TableColumn<EquipmentTM, String> id;

    @FXML
    private TableColumn<EquipmentTM, String> model;

    @FXML
    private TableColumn<EquipmentTM, String> status;

    @FXML
    private TableView<EquipmentTM> tblCategory;

    @FXML
    private TableColumn<EquipmentTM, Integer> year;

    @FXML
    void addOnAction(ActionEvent event) {
        navigateToEquipmentDetailsForm();
    }

    private void navigateToEquipmentDetailsForm() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/equipmentDetails.fxml"));
        try {
            Parent parent = loader.load();
            Scene scene = new Scene(parent);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Equipment Details");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void deleteOnAction(ActionEvent event) {
        EquipmentTM selected = tblCategory.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        try {
            equipmentService.deleteEquipment(selected.getId());
            refreshOnAction(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void editOnAction(ActionEvent event) {
        EquipmentTM selected = tblCategory.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/equipmentDetails.fxml"));
        try {
            Parent parent = loader.load();
            EquipmentDetailsFormController ctrl = loader.getController();
            ctrl.setEquipment(new EquipmentDto(
                    selected.getId(),
                    selected.getCode(),
                    selected.getBrand(),
                    selected.getModel(),
                    selected.getYear(),
                    selected.getStatus(),
                    selected.getDailyPrice(),
                    selected.getDeposit(),
                    selected.getCategory(),
                    selected.getBranch()
            ));
            Scene scene = new Scene(parent);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Edit Equipment");
            stage.showAndWait();
            refreshOnAction(event);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void refreshOnAction(ActionEvent event) {
        equipmentObservable.clear();
        loadAllEquipment();
    }

    @FXML
    void tableClickOnAction(MouseEvent event) throws Exception {
        //loadTableData();
    }

    
    private ObservableList<EquipmentTM> equipmentObservable = FXCollections.observableArrayList();

    public void initialize() throws Exception {
        id.setCellValueFactory(cellData -> cellData.getValue().idProperty());
        code.setCellValueFactory(cellData -> cellData.getValue().codeProperty());
        category.setCellValueFactory(cellData -> cellData.getValue().categoryProperty());
        branch.setCellValueFactory(cellData -> cellData.getValue().branchProperty());
        brand.setCellValueFactory(cellData -> cellData.getValue().brandProperty());
        model.setCellValueFactory(cellData -> cellData.getValue().modelProperty());
        year.setCellValueFactory(cellData -> cellData.getValue().yearProperty().asObject());
        dailyPrice.setCellValueFactory(cellData -> cellData.getValue().dailyPriceProperty().asObject());
        deposit.setCellValueFactory(cellData -> cellData.getValue().depositProperty().asObject());
        status.setCellValueFactory(cellData -> cellData.getValue().statusProperty());

        tblCategory.setEditable(true);

        id.setCellFactory(TextFieldTableCell.forTableColumn());
        id.setOnEditCommit(e -> e.getRowValue().setId(e.getNewValue()));
        code.setOnEditCommit(e -> e.getRowValue().setCode(e.getNewValue()));
        category.setOnEditCommit(e -> e.getRowValue().setCategory(e.getNewValue()));
        branch.setOnEditCommit(e -> e.getRowValue().setBranch(e.getNewValue()));
        brand.setOnEditCommit(e -> e.getRowValue().setBrand(e.getNewValue()));
        model.setOnEditCommit(e -> e.getRowValue().setModel(e.getNewValue()));
        year.setOnEditCommit(e -> e.getRowValue().setYear(e.getNewValue()));
        dailyPrice.setOnEditCommit(e -> e.getRowValue().setDailyPrice(e.getNewValue()));
        deposit.setOnEditCommit(e -> e.getRowValue().setDeposit(e.getNewValue()));
        status.setOnEditCommit(e -> e.getRowValue().setStatus(e.getNewValue()));

        loadTableData();
        //loadAllEquipment();
    }

    private void loadTableData() throws Exception {
        ArrayList<EquipmentDto> allEquipment = EquipmentController.getAllEquipment();
        tblCategory.getItems().clear();
        if (allEquipment != null) {
            for (EquipmentDto equipment : allEquipment) {
                EquipmentTM tm = new EquipmentTM(
                        equipment.getId(),
                        equipment.getCode(),
                        equipment.getCategory(),
                        equipment.getBranch(),
                        equipment.getBrand(),
                        equipment.getModel(),
                        equipment.getYear(),
                        equipment.getDailyPrice(),
                        equipment.getDeposit(),
                        equipment.getStatus()
                );
                tblCategory.getItems().add(tm);
            }
        }
    }

    
    private void loadAllEquipment() {
        try {
            ArrayList<EquipmentDto> allEquipment = getAllEquipment();
            equipmentObservable.clear();
            for (EquipmentDto dto : allEquipment) {
                EquipmentTM tm = new EquipmentTM(
                        dto.getId(),
                        dto.getCode(),
                        dto.getCategory(),
                        dto.getBranch(),
                        dto.getBrand(),
                        dto.getModel(),
                        dto.getYear(),
                        dto.getDailyPrice(),
                        dto.getDeposit(),
                        dto.getStatus()
                );
                equipmentObservable.add(tm);
            }
            tblCategory.setItems(equipmentObservable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    

    /*
    private void loadTableData() {
        ObservableList<EquipmentEntity> list = FXCollections.observableArrayList();

        try {
            ArrayList<EquipmentDto> allEquipment = getAllEquipment();
            for (EquipmentDto dto : allEquipment) {
                EquipmentEntity entity = new EquipmentEntity(
                        dto.getId(),
                        dto.getCode(),
                        dto.getCategory(),
                        dto.getBranch(),
                        dto.getModel(),
                        dto.getBrand(),
                        dto.getYear(),
                        dto.getDailyPrice(),
                        dto.getDeposit(),
                        dto.getStatus()
                );
                list.add(entity);
            }
            tblCategory.setItems(list);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    */

    private static ArrayList<EquipmentDto> getAllEquipment() throws Exception {
        ArrayList<EquipmentDto> equipmentList = equipmentService.getAllEquipment();
        return equipmentList;
    }

}
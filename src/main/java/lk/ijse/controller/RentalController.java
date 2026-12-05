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
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import lk.ijse.dto.tm.RentalTM;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.RentalService;

import java.sql.Date;
import java.util.ArrayList;

public class RentalController {
    // private RentalService rentalService = (RentalService) ServiceFactory.getInstance()
    //         .getService(ServiceFactory.ServiceType.RENTAL);

    @FXML
    private TableColumn<RentalTM, String> branchName;

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnRefresh;

    @FXML
    private Button btnReturn;

    @FXML
    private TableColumn<RentalTM, String> customerName;

    @FXML
    private TableColumn<RentalTM, Date> endDate;

    @FXML
    private TableColumn<RentalTM, String> equipmentCode;

    @FXML
    private TableColumn<RentalTM, Double> finalAmount;

    @FXML
    private TableColumn<RentalTM, String> paymentStatus;

    @FXML
    private TableColumn<RentalTM, String> rentalId;

    @FXML
    private TableColumn<RentalTM, String> rentalStatus;

    @FXML
    private TableColumn<RentalTM, Date> startDate;

    @FXML
    private TableView<RentalTM> tblRental;

    @FXML
    void addOnAction(ActionEvent event) {
        navigateToRentalDetailsForm();
    }

    private void navigateToRentalDetailsForm() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/RentalManagementDatails.fxml"));
        try {
            Parent parent = loader.load();
            Scene scene = new Scene(parent);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("New Rental");
            stage.showAndWait();
            initialize();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void refreshOnAction(ActionEvent event) {
        loadRentals();
    }

    @FXML
    void returnOnAction(ActionEvent event) {
        RentalTM selected = tblRental.getSelectionModel().getSelectedItem();
        if (selected == null || !"Active".equals(selected.getRentalStatus())) {
            javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.WARNING);
            alert.setTitle("Warning");
            alert.setHeaderText(null);
            alert.setContentText("Please select an active rental to return!");
            alert.showAndWait();
            return;
        }
        // Navigate to return form or handle return here
        // try {
        //     rentalService.returnRental(selected.getRentalId(), new Date(System.currentTimeMillis()), 0.0, 0.0, null, "Admin");
        //     loadRentals();
        //     javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
        //     alert.setTitle("Success");
        //     alert.setHeaderText(null);
        //     alert.setContentText("Equipment returned successfully!");
        //     alert.showAndWait();
        // } catch (Exception e) {
        //     javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
        //     alert.setTitle("Error");
        //     alert.setHeaderText(null);
        //     alert.setContentText("Error returning equipment: " + e.getMessage());
        //     alert.showAndWait();
        //     e.printStackTrace();
        // }
    }

    @FXML
    void tableClickOnAction(MouseEvent event) {
    }

    @FXML
    public void initialize() {
        rentalId.setCellValueFactory(new PropertyValueFactory<>("rentalId"));
        equipmentCode.setCellValueFactory(new PropertyValueFactory<>("equipmentCode"));
        customerName.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        branchName.setCellValueFactory(new PropertyValueFactory<>("branchName"));
        startDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        endDate.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        finalAmount.setCellValueFactory(new PropertyValueFactory<>("finalAmount"));
        rentalStatus.setCellValueFactory(new PropertyValueFactory<>("rentalStatus"));
        paymentStatus.setCellValueFactory(new PropertyValueFactory<>("paymentStatus"));

        loadRentals();
    }

    private void loadRentals() {
        // try {
        //     ObservableList<RentalTM> rentalList = FXCollections.observableArrayList();
        //     ArrayList<lk.ijse.dto.RentalDto> allRentals = rentalService.getAllRentals();
        //     for (lk.ijse.dto.RentalDto dto : allRentals) {
        //         rentalList.add(new RentalTM(
        //                 dto.getRentalId(),
        //                 dto.getEquipmentCode(),
        //                 dto.getCustomerName(),
        //                 dto.getBranchName(),
        //                 dto.getStartDate(),
        //                 dto.getEndDate(),
        //                 dto.getFinalAmount(),
        //                 dto.getRentalStatus(),
        //                 dto.getPaymentStatus()
        //         ));
        //     }
        //     tblRental.setItems(rentalList);
        // } catch (Exception e) {
        //     e.printStackTrace();
        // }
    }
}

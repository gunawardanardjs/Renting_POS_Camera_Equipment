/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import lk.ijse.dto.tm.RentalTM;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.RentalService;

import java.sql.Date;
import java.util.ArrayList;

public class OverdueRentalController {
    // private RentalService rentalService = (RentalService) ServiceFactory.getInstance()
    //         .getService(ServiceFactory.ServiceType.RENTAL);

    @FXML
    private TableColumn<RentalTM, String> branchName;

    @FXML
    private Button btnRefresh;

    @FXML
    private Button btnUpdateStatus;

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
    private TableView<RentalTM> tblOverdueRental;

    @FXML
    void refreshOnAction(ActionEvent event) {
        loadOverdueRentals();
    }

    @FXML
    void updateStatusOnAction(ActionEvent event) {
        // try {
        //     rentalService.updateOverdueStatus();
        //     loadOverdueRentals();
        //     Alert alert = new Alert(Alert.AlertType.INFORMATION);
        //     alert.setTitle("Success");
        //     alert.setHeaderText(null);
        //     alert.setContentText("Overdue status updated successfully!");
        //     alert.showAndWait();
        // } catch (Exception e) {
        //     Alert alert = new Alert(Alert.AlertType.ERROR);
        //     alert.setTitle("Error");
        //     alert.setHeaderText(null);
        //     alert.setContentText("Error updating overdue status: " + e.getMessage());
        //     alert.showAndWait();
        //     e.printStackTrace();
        // }
    }

    @FXML
    void tableClickOnAction(MouseEvent event) {
    }

    @FXML
    public void initialize() {
        // rentalId.setCellValueFactory(new PropertyValueFactory<>("rentalId"));
        // equipmentCode.setCellValueFactory(new PropertyValueFactory<>("equipmentCode"));
        // customerName.setCellValueFactory(new PropertyValueFactory<>("customerName"));
        // branchName.setCellValueFactory(new PropertyValueFactory<>("branchName"));
        // startDate.setCellValueFactory(new PropertyValueFactory<>("startDate"));
        // endDate.setCellValueFactory(new PropertyValueFactory<>("endDate"));
        // finalAmount.setCellValueFactory(new PropertyValueFactory<>("finalAmount"));
        // rentalStatus.setCellValueFactory(new PropertyValueFactory<>("rentalStatus"));
        // paymentStatus.setCellValueFactory(new PropertyValueFactory<>("paymentStatus"));

        // loadOverdueRentals();
    }

    private void loadOverdueRentals() {
        // try {
        //     ObservableList<RentalTM> rentalList = FXCollections.observableArrayList();
        //     ArrayList<lk.ijse.dto.RentalDto> overdueRentals = rentalService.getOverdueRentals();
        //     for (lk.ijse.dto.RentalDto dto : overdueRentals) {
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
        //     tblOverdueRental.setItems(rentalList);
        // } catch (Exception e) {
        //     e.printStackTrace();
        // }
    }
}

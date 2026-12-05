/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.controller;

/**
 *
 * @author Jalina Sandaru
 */
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;


// just a commit
public class AdminViewController {

    @FXML
    private AnchorPane contentPane;

    @FXML
    private Label branch;

    @FXML
    private Label category;

    @FXML
    private Label customer;

    @FXML
    private Label dashboard;

    @FXML
    private Label equipment;

    @FXML
    private Label overdueRental;

    @FXML
    private Label raservation;

    @FXML
    private Label rental;

    @FXML
    private Label report;

    @FXML
    void branchOnClick(MouseEvent event) {
        loadUI("branch.fxml");
    }

    @FXML
    void categoryOnClick(MouseEvent event) {
        loadUI("category.fxml");
    }

    @FXML
    void customerOnClick(MouseEvent event) {
        loadUI("customer.fxml");
    }

    @FXML
    void dashboardOnClick(MouseEvent event) {
        loadUI("Dashboard.fxml");
    }

   void dashboardOnClickWithoutMouse() {
       loadUI("adminView.fxml");
   }

    @FXML
    public void initialize() {
        dashboardOnClick(null);
//         Load dashboard by default
//        dashboardOnClickWithoutMouse();
    }

    @FXML
    void equipmentOnClick(MouseEvent event) {
        loadUI("equipment.fxml");
    }

    @FXML
    void overdue_rentalOnClick(MouseEvent event) {
        loadUI("overdueRental.fxml");
    }

    @FXML
    void rentalOnClick(MouseEvent event) {
        loadUI("rental.fxml");
    }

    @FXML
    void reportOnClick(MouseEvent event) {
        loadUI("reports.fxml");
    }

    @FXML
    void reservationOnClick(MouseEvent event) {
        loadUI("reservation.fxml");
    }

    private void loadUI(String fxml) {
        try {
            Parent root = FXMLLoader.<Parent>load(
                    getClass().getResource("/lk/ijse/" + fxml));

            contentPane.getChildren().clear();
            contentPane.getChildren().add(root);
            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
package lk.ijse.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import lk.ijse.dao.CrudUtil;

import java.sql.ResultSet;

public class DashboardController {
    
    @FXML
    private Label lblTotalEquipment;
    
    @FXML
    private Label lblActiveRentals;
    
    @FXML
    private Label lblOverdueItems;
    
    @FXML
    public void initialize() {
        loadStatistics();
    }
    
    private void loadStatistics() {
        try {
            // Load Total Equipment Count
            ResultSet rs = CrudUtil.executeQuery("SELECT COUNT(*) as count FROM Equipment");
            if (rs.next()) {
                lblTotalEquipment.setText(String.valueOf(rs.getInt("count")));
            }
            
            // Load Active Rentals Count
            rs = CrudUtil.executeQuery("SELECT COUNT(*) as count FROM Rental WHERE rental_status='Active'");
            if (rs.next()) {
                lblActiveRentals.setText(String.valueOf(rs.getInt("count")));
            }
            
            // Load Overdue Items Count
            rs = CrudUtil.executeQuery(
                "SELECT COUNT(*) as count FROM Rental WHERE rental_status='Overdue' OR (rental_status='Active' AND end_date < CURDATE())"
            );
            if (rs.next()) {
                lblOverdueItems.setText(String.valueOf(rs.getInt("count")));
            }
        } catch (Exception e) {
            e.printStackTrace();
            lblTotalEquipment.setText("0");
            lblActiveRentals.setText("0");
            lblOverdueItems.setText("0");
        }
    }
    
    @FXML
    void newRentalOnAction(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/rentalDetails.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("New Rental");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    void addCustomerOnAction(javafx.event.ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/customerDetails.fxml"));
            Stage stage = new Stage();
            stage.setScene(new Scene(loader.load()));
            stage.setTitle("Add Customer");
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    void refreshOnAction(javafx.event.ActionEvent event) {
        loadStatistics();
    }
}
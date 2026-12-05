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
import lk.ijse.dto.CustomerDto;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.CustomerService;

public class CustomerController {
     private CustomerService customerService = (CustomerService) ServiceFactory.getInstance()
             .getService(ServiceFactory.ServiceType.CUSTOMER);

    @FXML
    private TableColumn<CustomerDto, String> address;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnDelete;
    @FXML
    private Button btnEdit;
    @FXML
    private Button btnRefresh;
    @FXML
    private TableColumn<CustomerDto, String> contact;
    @FXML
    private TableColumn<CustomerDto, String> email;
    @FXML
    private TableColumn<CustomerDto, String> fullName;
    @FXML
    private TableColumn<CustomerDto, String> id;
    @FXML
    private TableColumn<CustomerDto, String> membershipLevel;
    @FXML
    private TableColumn<CustomerDto, String> nic;
    @FXML
    private TableColumn<CustomerDto, String> status;
    @FXML
    private TableView<CustomerDto> tblCategory;

    @FXML
    void addOnAction(ActionEvent event) {
        navigateToCustomerDetailsForm();
    }

    private void navigateToCustomerDetailsForm() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/customerDetails.fxml"));
        try {
            Parent parent = loader.load();
            Scene scene = new Scene(parent);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Customer Details");
            stage.showAndWait();
            initialize();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void deleteOnAction(ActionEvent event) {
         CustomerDto selected = tblCategory.getSelectionModel().getSelectedItem();
         if (selected == null)
             return;
         try {
             customerService.deleteCustomer(selected.getId());
             refreshOnAction(event);
         } catch (Exception e) {
             e.printStackTrace();
         }
    }

    @FXML
    void editOnAction(ActionEvent event) {
        CustomerDto selected = tblCategory.getSelectionModel().getSelectedItem();
        if (selected == null)
            return;
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/customerDetails.fxml"));
        try {
            Parent parent = loader.load();
            CustomerDetailsFormController ctrl = loader.getController();
            ctrl.setCustomer(selected);
            Scene scene = new Scene(parent);
            Stage stage = new Stage();
            stage.setScene(scene);
            stage.setTitle("Edit Customer");
            stage.showAndWait();
            initialize();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void refreshOnAction(ActionEvent event) {
        loadCustomers();
    }

    @FXML
    void tableClickOnAction(MouseEvent event) {
    }

    @FXML
    public void initialize() {
        id.setCellValueFactory(new PropertyValueFactory<>("id"));
        fullName.setCellValueFactory(new PropertyValueFactory<>("name"));
        nic.setCellValueFactory(new PropertyValueFactory<>("nic"));
        contact.setCellValueFactory(new PropertyValueFactory<>("phone"));
        email.setCellValueFactory(new PropertyValueFactory<>("email"));
        address.setCellValueFactory(new PropertyValueFactory<>("address"));
        status.setCellValueFactory(new PropertyValueFactory<>("status"));
        membershipLevel.setCellValueFactory(new PropertyValueFactory<>("membershipLevel"));

        loadCustomers();
    }

    private void loadCustomers() {
         try {
             tblCategory.getItems().clear();
             tblCategory.getItems().addAll(customerService.getAllCustomers());
         } catch (Exception e) {
             e.printStackTrace();
         }
    }
}
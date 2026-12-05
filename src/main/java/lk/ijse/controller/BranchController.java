package lk.ijse.controller;

import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import lk.ijse.dto.BranchDto;
import lk.ijse.service.ServiceFactory;
import lk.ijse.service.custom.BranchService;

public class BranchController {
   private BranchService branchService = (BranchService) ServiceFactory.getInstance().getService(ServiceFactory.ServiceType.BRANCH);

    @FXML
    private TableColumn<BranchDto, String> address;
    @FXML
    private Button btnAdd;
    @FXML
    private Button btnDelete;
    @FXML
    private Button btnEdit;
    @FXML
    private Button btnRefresh;
    @FXML
    private TableColumn<BranchDto, String> contact;
    @FXML
    private TableColumn<BranchDto, String> id;
    @FXML
    private TableColumn<BranchDto, String> name;
    @FXML
    private TableColumn<BranchDto, String> status;
    @FXML
    private TableView<BranchDto> tblCategory;

    @FXML
    void addOnAction(ActionEvent event) {
        navigateToBranchDetailsForm();
    }

    private void navigateToBranchDetailsForm() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/branchDetails.fxml"));
        try {
            Stage stage = new Stage();
            stage.setScene(new javafx.scene.Scene(loader.load()));
            stage.setTitle("Branch Details");
            stage.showAndWait();
            initialize();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void deleteOnAction(ActionEvent event) {
        BranchDto selected = tblCategory.getSelectionModel().getSelectedItem();
        if (selected == null)
            return;
        try {
            branchService.deleteBranch(selected.getId());
            refreshOnAction(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void editOnAction(ActionEvent event) {
        BranchDto selected = tblCategory.getSelectionModel().getSelectedItem();
        if (selected == null)
            return;
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/branchDetails.fxml"));
        try {
            Stage stage = new Stage();
            stage.setScene(new javafx.scene.Scene(loader.load()));
            BranchDetailsFormController ctrl = loader.getController();
            ctrl.setBranch(selected);
            stage.setTitle("Edit Branch");
            stage.showAndWait();
            initialize();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void refreshOnAction(ActionEvent event) {
        loadBranches();
    }

    @FXML
    void tableClickOnAction(MouseEvent event) {
    }

    @FXML
    public void initialize() {
        // Set cell value factories
        id.setCellValueFactory(new PropertyValueFactory<>("id"));
        name.setCellValueFactory(new PropertyValueFactory<>("name"));
        address.setCellValueFactory(new PropertyValueFactory<>("address"));
        contact.setCellValueFactory(new PropertyValueFactory<>("contact"));
        status.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadBranches();
    }

    private void loadBranches() {
        try {
            ArrayList<BranchDto> allBranches = branchService.getAllBranches();
            tblCategory.setItems(FXCollections.observableArrayList(allBranches));
        } catch (Exception e) {
            new Alert(Alert.AlertType.ERROR, "Failed to load branches!").show();
            e.printStackTrace();
        }
    }
}
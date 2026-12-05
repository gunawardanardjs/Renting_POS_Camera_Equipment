/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.controller;
import java.io.IOException;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import lk.ijse.dao.custom.impl.UserDaoImpl;
import lk.ijse.entity.UserEntity;
import lk.ijse.service.custom.impl.LoginServiceImpl;

public class LoginController {
    private final UserDaoImpl userDAO = new UserDaoImpl();

    @FXML
    private Button loginBtn;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label passwordLbl;

    @FXML
    private TextField userNameField;

    @FXML
    private Label userNameLbl;

    @FXML
    private Label messageLbl;

    @FXML
    void loginOnAction(ActionEvent event) throws IOException {
        String username = userNameField.getText().trim();
        String password = passwordField.getText().trim();
        messageLbl.setText("");
        if (username.isEmpty()) {
            messageLbl.setText("Username cannot be empty.");
            return;
        }
        if (password.isEmpty()) {
            messageLbl.setText("Password cannot be empty.");
            return;
        }
        // LoginDto not needed here; authentication is done via DAO

        try {
            UserEntity user = userDAO.authenticate(username, password);
            if (user != null) {
                LoginServiceImpl.getInstance().setCurrentUser(user);
                messageLbl.setText("Login successful! Welcome " + user.getUserName());
                try {
                    //FXMLLoader loader = new FXMLLoader(getClass().getResource("/lk/ijse/adminView.fxml"));
                    //Parent managerRoot = loader.load();
                    FXMLLoader loader;

                    // Load the appropriate view based on user role 
                    if (user.getRole().equals("Admin")) {
                        loader = new FXMLLoader(getClass().getResource("/lk/ijse/adminView.fxml"));
                    } else if (user.getRole().equals("Branch Manager")) {
                        loader = new FXMLLoader(getClass().getResource("/lk/ijse/managerView.fxml"));
                    } else {
                        loader = new FXMLLoader(getClass().getResource("/lk/ijse/staffView.fxml"));
                    }

                    Parent managerRoot = loader.load();

                    Stage managerStage = new Stage();
                    managerStage.setScene(new Scene(managerRoot));
                    if (user.getRole().equals("Admin")) {
                        managerStage.setTitle("Admin View");
                    } else if (user.getRole().equals("Branch Manager")) {
                        managerStage.setTitle("Manager View");
                    } else {
                        managerStage.setTitle("Staff View");
                    }
                    //managerStage.setTitle("Manager View");
                    managerStage.show();

                    // hide the login window
                    ((Node) event.getSource()).getScene().getWindow().hide();
                } catch (IOException ioe) {
                    messageLbl.setText("Unable to load manager view: " + ioe.getMessage());
                    ioe.printStackTrace();
                }
            } else {
                messageLbl.setText("Invalid username or password");
            }
        } catch (Exception e) {
            messageLbl.setText("Login error: " + e.getMessage());
            e.printStackTrace();
        }

        /*
         * String username = userNameField.getText().trim();
         * String password = passwordField.getText().trim();
         * 
         * messageLbl.setText("");
         * if (username.isEmpty()) {
         * messageLbl.setText("Username cannot be empty.");
         * return;
         * }
         * if (password.isEmpty()) {
         * messageLbl.setText("Password cannot be empty.");
         * return;
         * }
         * 
         * LoginDto loginDto = new LoginDto(username, password);
         * 
         * try {
         * UserEntity user = userDAO.authenticate(username, password);
         * 
         * if (user != null) {
         * SessionManager.getInstance().setCurrentUser(user);
         * messageLbl.setText("Login successful! Welcome " + user.getUserName());
         * 
         * // Load manager view
         * FXMLLoader loader = new
         * FXMLLoader(getClass().getResource("/lk/ijse/managerView.fxml"));
         * Parent managerRoot = loader.load();
         * Scene managerScene = new Scene(managerRoot);
         * 
         * Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
         * stage.setScene(managerScene);
         * stage.setTitle("Manager View");
         * stage.show();
         * } else {
         * messageLbl.setText("Invalid username or password");
         * }
         * 
         * } catch (IOException e) {
         * messageLbl.setText("Unable to load manager view");
         * e.printStackTrace();
         * } catch (Exception e) {
         * messageLbl.setText("Login error: " + e.getMessage());
         * e.printStackTrace();
         * }
         */
    }
}

/*
 * // SessionManager.java
 * package lk.ijse.util;
 * 
 * import lk.ijse.entity.UserEntity;
 * 
 * public class SessionManager {
 * private static SessionManager instance;
 * private UserEntity currentUser;
 * 
 * private SessionManager() {}
 * 
 * public static SessionManager getInstance() {
 * if (instance == null) {
 * instance = new SessionManager();
 * }
 * return instance;
 * }
 * 
 * public void setCurrentUser(UserEntity user) {
 * this.currentUser = user;
 * }
 * 
 * public UserEntity getCurrentUser() {
 * return currentUser;
 * }
 * 
 * public boolean isLoggedIn() {
 * return currentUser != null;
 * }
 * 
 * public void logout() {
 * currentUser = null;
 * }
 * 
 * public boolean hasRole(String role) {
 * return currentUser != null && currentUser.getRole().equals(role);
 * }
 * 
 * public boolean isAdmin() {
 * return hasRole("Admin");
 * }
 * 
 * public boolean isBranchManager() {
 * return hasRole("Branch Manager");
 * }
 * 
 * public boolean isStaff() {
 * return hasRole("Staff");
 * }
 * }
 * 
 */
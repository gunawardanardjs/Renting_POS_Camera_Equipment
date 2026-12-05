/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lk.ijse.util;

/**
 *
 * @author Jalina Sandaru
 */
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;

public class NavigationUtil {

    public static void loadUI(AnchorPane container, String fxml) {
        try {
                Parent root = FXMLLoader.load(
                    NavigationUtil.class.getResource("/lk/ijse/" + fxml)
                );

            container.getChildren().clear();
            container.getChildren().add(root);

            AnchorPane.setTopAnchor(root, 0.0);
            AnchorPane.setBottomAnchor(root, 0.0);
            AnchorPane.setLeftAnchor(root, 0.0);
            AnchorPane.setRightAnchor(root, 0.0);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
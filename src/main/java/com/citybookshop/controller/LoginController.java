package com.citybookshop.controller;

import com.citybookshop.model.User;
import com.citybookshop.util.FileUtil;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.util.List;

public class LoginController {

    @FXML
    private TextField txtUsername;

    @FXML
    private PasswordField txtPassword;

    @FXML
    private Label lblMessage;

    @FXML
    private void handleLogin() {

        String username = txtUsername.getText();
        String password = txtPassword.getText();

        List<User> users = FileUtil.loadUsers();

        for (User user : users) {

            if (user.getUsername().equals(username) &&
                    user.getPassword().equals(password)) {

                openDashboard(user.getRole());
                return;
            }
        }

        lblMessage.setText("Invalid Credentials!");
    }

    private void openDashboard(String role) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/citybookshop/dashboard.fxml"));

            Stage stage = new Stage();
            Scene scene = new Scene(loader.load(), 800, 600);
            scene.getStylesheets().add(getClass().getResource("/com/citybookshop/style.css").toExternalForm());

            DashboardController controller = loader.getController();
            controller.setUserRole(role);

            stage.setScene(scene);
            stage.setTitle("City Bookshop Dashboard");
            stage.show();

            Stage current = (Stage) txtUsername.getScene().getWindow();
            current.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
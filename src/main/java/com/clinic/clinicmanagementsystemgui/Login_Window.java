/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author husse
 */
package com.clinic.clinicmanagementsystemgui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Login_Window extends Application {

    // Initialize our backend controller brain
    private HospitalSystem system = new HospitalSystem();

    @Override
    public void start(Stage primaryStage) { 
        primaryStage.setTitle("Clinic Management System - Portal");

        // 1. Root Container with professional padding and layout spacing
        VBox root = new VBox(20);
        root.setPadding(new Insets(30, 40, 30, 40));
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #f4f6f9;"); // Light modern background

        // 2. Window Title Header
        Text headerTitle = new Text("WELCOME TO THE CLINIC");
        headerTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));
        headerTitle.setStyle("-fx-fill: #2c3e50;"); // Deep slate blue color

        // 3. Grid Form for inputs
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(15);

        // Role Selection Dropdown
        Label roleLabel = new Label("Login As:");
        roleLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        ComboBox<String> roleComboBox = new ComboBox<>();
        roleComboBox.getItems().addAll("Admin", "Doctor", "Patient");
        roleComboBox.setValue("Admin"); // Default selection
        roleComboBox.setPrefWidth(200);

        // Username Field
        Label userLabel = new Label("Username:");
        userLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        TextField userTextField = new TextField();
        userTextField.setPromptText("Enter your username");

        // Password Field
        Label passLabel = new Label("Password:");
        passLabel.setFont(Font.font("Segoe UI", FontWeight.SEMI_BOLD, 14));
        PasswordField passBox = new PasswordField();
        passBox.setPromptText("Enter your password");

        // Arrange elements inside the grid layout
        grid.add(roleLabel, 0, 0);
        grid.add(roleComboBox, 1, 0);
        grid.add(userLabel, 0, 1);
        grid.add(userTextField, 1, 1);
        grid.add(passLabel, 0, 2);
        grid.add(passBox, 1, 2);

        // 4. Action Login Button
        Button loginBtn = new Button("Sign In");
        loginBtn.setPrefWidth(120);
        loginBtn.setStyle("-fx-background-color: #3498db; -fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px; -fx-background-radius: 5;");
        
        // Status Message Text (for errors or success)
        Text statusMessage = new Text();
        statusMessage.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 13));

       // 5. Button Click Interaction Logic (Connecting GUI to Backend)
        loginBtn.setOnAction(e -> {
            String selectedRole = roleComboBox.getValue();
            String username = userTextField.getText();
            String password = passBox.getText();

            // Clear previous message states
            statusMessage.setText("");

            // Basic validation check
            if (username.isEmpty() || password.isEmpty()) {
                statusMessage.setStyle("-fx-fill: #e74c3c;"); // Red color for errors
                statusMessage.setText("Fields cannot be left empty!");
                return;
            }

            // Execute the system login query from HospitalSystem backend
            Users loggedInUser = system.login(username, password);

            if (loggedInUser != null) {
                // Cross-check if the actual database account matches their selected role type
                if (selectedRole.equals("Admin") && loggedInUser instanceof Admin) {
                    statusMessage.setStyle("-fx-fill: #2ecc71;"); // Green color for success
                    statusMessage.setText("Success! Loading Admin Panel...");
                    
                    // Redirects to your brand-new AdminDashboard scene!
                    Admin_Dashboard adminDashboard = new Admin_Dashboard(primaryStage, system);
                    adminDashboard.show();
                    
                } else if (selectedRole.equals("Doctor") && loggedInUser instanceof Doctor) {
                    statusMessage.setStyle("-fx-fill: #2ecc71;");
                    statusMessage.setText("Success! Loading Doctor Dashboard...");
                    // We will add Doctor redirect here next
                    Doctor_Dashboard docDashboard = new Doctor_Dashboard(primaryStage, system, (Doctor) loggedInUser);
                    docDashboard.show();
                    
                } else if (selectedRole.equals("Patient") && loggedInUser instanceof Patient) {
                    statusMessage.setStyle("-fx-fill: #2ecc71;");
                    statusMessage.setText("Success! Welcome back, " + loggedInUser.getName());
                    // We will add Patient redirect here next
                    Patient_Dashboard patientDashboard = new Patient_Dashboard(primaryStage, system, (Patient) loggedInUser);
                    patientDashboard.show();
                    
                } else {
                    statusMessage.setStyle("-fx-fill: #e74c3c;");
                    statusMessage.setText("Role mismatch! Check account type choice.");
                }
            } else {
                statusMessage.setStyle("-fx-fill: #e74c3c;");
                statusMessage.setText("Invalid credentials. Try again.");
            }
        });

        // Add everything together into the root view layout container
        root.getChildren().addAll(headerTitle, grid, loginBtn, statusMessage);

        // 6. Set the scene and display the window stage
        Scene scene = new Scene(root, 450, 350);
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

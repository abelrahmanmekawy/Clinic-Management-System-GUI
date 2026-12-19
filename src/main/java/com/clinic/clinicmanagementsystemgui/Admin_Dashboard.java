/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.clinic.clinicmanagementsystemgui;

/**
 *
 * @author husse
 */

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Admin_Dashboard {

    private HospitalSystem system;
    private Stage stage;

    // Constructor saves the main stage and your running backend instance
    public Admin_Dashboard(Stage stage, HospitalSystem system) {
        this.stage = stage;
        this.system = system;
    }

    public void show() {
        // Core Layout Pane: Left sidebar, Center dynamic workspace
        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: #f4f6f9;");

        // ==========================================
        // 1. SIDEBAR NAVIGATION MENU
        // ==========================================
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #2c3e50;"); // Deep Dark Blue Sidebar
        sidebar.setAlignment(Pos.TOP_CENTER);

        Text sidebarTitle = new Text("ADMIN PANEL");
        sidebarTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 18));
        sidebarTitle.setStyle("-fx-fill: white;");

        // Navigation Buttons
        Button btnAddDoc = createNavButton("Add New Doctor");
        Button btnRegisterPatient = createNavButton("Register Patient");
        Button btnViewStats = createNavButton("Clinic Statistics");
        Button btnLogout = createNavButton("Logout");
        btnLogout.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white; -fx-font-weight: bold;"); // Red Logout Button

        sidebar.getChildren().addAll(sidebarTitle, new Separator(), btnAddDoc, btnRegisterPatient, btnViewStats, btnLogout);
        mainLayout.setLeft(sidebar);

        // ==========================================
        // 2. DYNAMIC WORKSPACE (CENTER)
        // ==========================================
        VBox workspace = new VBox(20);
        workspace.setPadding(new Insets(30));
        workspace.setAlignment(Pos.CENTER);
        
        Text welcomeText = new Text("Welcome to the Command Center\nSelect an operation from the sidebar.");
        welcomeText.setFont(Font.font("Segoe UI", FontWeight.NORMAL, 16));
        welcomeText.setStyle("-fx-fill: #7f8c8d; -fx-text-alignment: center;");
        workspace.getChildren().add(welcomeText);
        
        mainLayout.setCenter(workspace);

        // ==========================================
        // 3. NAVIGATION INTERACTION LOGIC
        // ==========================================
        
        // Switch to the "Add Doctor" Visual Form
        btnAddDoc.setOnAction(e -> mainLayout.setCenter(buildAddDoctorForm()));

        // Switch to the "Register Patient" Visual Form
        btnRegisterPatient.setOnAction(e -> mainLayout.setCenter(buildRegisterPatientForm()));

        // Switch to the "Statistics View" (Satisfies requirement checks)
        btnViewStats.setOnAction(e -> {
            VBox statsBox = new VBox(15);
            statsBox.setPadding(new Insets(30));
            statsBox.setAlignment(Pos.TOP_LEFT);

            Text title = new Text("Clinic System Statistics");
            title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));
            
            // Real-time backend counter calls
            Label lblDocs = new Label("Total Registered Doctors: " + system.getAllDoctors().size());
            Label lblPatients = new Label("Total Registered Patients: " + system.getAllPatients().size());
            Label lblApps = new Label("Total Scheduled Appointments: " + system.getAllAppointments().size());
            
            lblDocs.setFont(Font.font(14)); lblPatients.setFont(Font.font(14)); lblApps.setFont(Font.font(14));

            statsBox.getChildren().addAll(title, new Separator(), lblDocs, lblPatients, lblApps);
            mainLayout.setCenter(statsBox);
        });

        // Logout Action redirecting back to Screen 1
        btnLogout.setOnAction(e -> {
            Login_Window loginWin = new Login_Window();
            loginWin.start(stage); // Re-boots the Login interface on the exact same stage window
        });

        // Display Scene
        Scene adminScene = new Scene(mainLayout, 800, 550);
        stage.setScene(adminScene);
        stage.centerOnScreen();
    }

    // Helper to generate uniformly styled navigation side-buttons
    private Button createNavButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(180);
        btn.setPrefHeight(35);
        btn.setStyle("-fx-background-color: #34495e; -fx-text-fill: #ecf0f1; -fx-font-size: 13px; -fx-cursor: hand;");
        return btn;
    }

    // Dynamic Form Builder: Adds a Doctor to text file database via GUI inputs
    private VBox buildAddDoctorForm() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(20));

        Text title = new Text("Add New Doctor Profile");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(12);

        TextField nameField = new TextField(); TextField userField = new TextField();
        PasswordField passField = new PasswordField(); TextField phoneField = new TextField();
        TextField specField = new TextField(); TextField deptField = new TextField();

        grid.add(new Label("Full Name:"), 0, 0); grid.add(nameField, 1, 0);
        grid.add(new Label("Username:"), 0, 1); grid.add(userField, 1, 1);
        grid.add(new Label("Password:"), 0, 2); grid.add(passField, 1, 2);
        grid.add(new Label("Phone Number:"), 0, 3); grid.add(phoneField, 1, 3);
        grid.add(new Label("Specialization:"), 0, 4); grid.add(specField, 1, 4);
        grid.add(new Label("Department:"), 0, 5); grid.add(deptField, 1, 5);

        Button submitBtn = new Button("Add Doctor");
        submitBtn.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold;");
        Text status = new Text();

        submitBtn.setOnAction(evt -> {
            if (nameField.getText().isEmpty() || userField.getText().isEmpty() || passField.getText().isEmpty()) {
                status.setText("Error: Required fields are blank!");
                status.setStyle("-fx-fill: #e74c3c;");
                return;
            }
            // Execute the original backend method you wrote!
            system.addDoctor(nameField.getText(), userField.getText(), passField.getText(), 
                             phoneField.getText(), specField.getText(), deptField.getText());
            
            status.setText("Doctor created successfully and synced to text database!");
            status.setStyle("-fx-fill: #2ecc71;");
            
            // Clear input inputs
            nameField.clear(); userField.clear(); passField.clear(); phoneField.clear(); specField.clear(); deptField.clear();
        });

        box.getChildren().addAll(title, new Separator(), grid, submitBtn, status);
        return box;
    }

    // Dynamic Form Builder: Registers a Patient to text file database via GUI inputs
    private VBox buildRegisterPatientForm() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(20));

        Text title = new Text("Register New Patient");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 20));

        GridPane grid = new GridPane();
        grid.setHgap(10); grid.setVgap(12);

        TextField nameField = new TextField(); TextField userField = new TextField();
        PasswordField passField = new PasswordField(); TextField phoneField = new TextField();
        TextField ageField = new TextField(); TextField genderField = new TextField();

        grid.add(new Label("Full Name:"), 0, 0); grid.add(nameField, 1, 0);
        grid.add(new Label("Username:"), 0, 1); grid.add(userField, 1, 1);
        grid.add(new Label("Password:"), 0, 2); grid.add(passField, 1, 2);
        grid.add(new Label("Phone Number:"), 0, 3); grid.add(phoneField, 1, 3);
        grid.add(new Label("Age:"), 0, 4); grid.add(ageField, 1, 4);
        grid.add(new Label("Gender:"), 0, 5); grid.add(genderField, 1, 5);

        Button submitBtn = new Button("Register Patient");
        submitBtn.setStyle("-fx-background-color: #2ecc71; -fx-text-fill: white; -fx-font-weight: bold;");
        Text status = new Text();

        submitBtn.setOnAction(evt -> {
            try {
                int age = Integer.parseInt(ageField.getText());
                // Call your native backend method
                system.addPatient(nameField.getText(), userField.getText(), passField.getText(), 
                                  phoneField.getText(), age, genderField.getText());
                
                status.setText("Patient registered successfully!");
                status.setStyle("-fx-fill: #2ecc71;");
                nameField.clear(); userField.clear(); passField.clear(); phoneField.clear(); ageField.clear(); genderField.clear();
            } catch (NumberFormatException ex) {
                status.setText("Error: Age must be a valid integer number!");
                status.setStyle("-fx-fill: #e74c3c;");
            }
        });

        box.getChildren().addAll(title, new Separator(), grid, submitBtn, status);
        return box;
    }
}

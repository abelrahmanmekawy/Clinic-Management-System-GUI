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

public class Doctor_Dashboard {

    private Stage stage;
    private HospitalSystem system;
    private Doctor currentDoctor;

    // The constructor takes the stage, system brain, and the specific Doctor who logged in
    public Doctor_Dashboard(Stage stage, HospitalSystem system, Doctor doctor) {
        this.stage = stage;
        this.system = system;
        this.currentDoctor = doctor;
    }

    public void show() {
        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: #f4f6f9;");

        // ==========================================
        // SIDEBAR NAVIGATION
        // ==========================================
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #0f3d56;"); // Deep Teal sidebar for Doctors
        sidebar.setAlignment(Pos.TOP_CENTER);

        Text sidebarTitle = new Text("DR. " + currentDoctor.getName().toUpperCase());
        sidebarTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 16));
        sidebarTitle.setStyle("-fx-fill: white;");

        Button btnProfile = createNavButton("My Profile");
        Button btnPatients = createNavButton("Assigned Patients");
        Button btnAppointments = createNavButton("My Appointments");
        Button btnLogout = new Button("Logout");
        btnLogout.setPrefWidth(180);
        btnLogout.setPrefHeight(35);
        btnLogout.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");

        sidebar.getChildren().addAll(sidebarTitle, new Separator(), btnProfile, btnPatients, btnAppointments, btnLogout);
        mainLayout.setLeft(sidebar);

        // Default Central Workspace
        VBox workspace = new VBox(20);
        workspace.setPadding(new Insets(30));
        workspace.setAlignment(Pos.CENTER);
        Text welcomeText = new Text("Welcome back, Dr. " + currentDoctor.getName() + ".\nPlease select a panel from the sidebar menu.");
        welcomeText.setFont(Font.font("Segoe UI", 16));
        welcomeText.setStyle("-fx-fill: #7f8c8d;");
        workspace.getChildren().add(welcomeText);
        mainLayout.setCenter(workspace);

        // ==========================================
        // NAVIGATION HANDLERS
        // ==========================================
        btnProfile.setOnAction(e -> mainLayout.setCenter(buildProfileView()));
        btnPatients.setOnAction(e -> mainLayout.setCenter(buildPatientsView()));
        btnAppointments.setOnAction(e -> mainLayout.setCenter(buildAppointmentsView()));
        
        btnLogout.setOnAction(e -> {
            Login_Window loginWin = new Login_Window();
            loginWin.start(stage);
        });

        Scene scene = new Scene(mainLayout, 800, 550);
        stage.setScene(scene);
        stage.centerOnScreen();
    }

    private Button createNavButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(180);
        btn.setPrefHeight(35);
        btn.setStyle("-fx-background-color: #165b81; -fx-text-fill: white; -fx-font-size: 13px; -fx-cursor: hand;");
        return btn;
    }

    // PANEL 1: Profile View
    private VBox buildProfileView() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(30));

        Text title = new Text("My Professional Profile");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

        GridPane grid = new GridPane();
        grid.setHgap(20); grid.setVgap(15);
        grid.setStyle("-fx-background-color: white; -fx-padding: 20; -fx-background-radius: 10;");

        grid.add(new Label("Doctor ID:"), 0, 0); grid.add(new Label(currentDoctor.getId()), 1, 0);
        grid.add(new Label("Full Name:"), 0, 1); grid.add(new Label(currentDoctor.getName()), 1, 1);
        grid.add(new Label("Specialization:"), 0, 2); grid.add(new Label(currentDoctor.getSpecialization()), 1, 2);
        grid.add(new Label("Department:"), 0, 3); grid.add(new Label(currentDoctor.getDepartment()), 1, 3);
        grid.add(new Label("Contact Number:"), 0, 4); grid.add(new Label(currentDoctor.getPhoneNumber()), 1, 4);

        box.getChildren().addAll(title, new Separator(), grid);
        return box;
    }

    // PANEL 2: Assigned Patients List View
    private VBox buildPatientsView() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(30));

        Text title = new Text("Assigned Patients Directory");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

        ListView<String> patientListView = new ListView<>();
        
        if (currentDoctor.getAssignedPatients().isEmpty()) {
            patientListView.getItems().add("No active patients currently assigned to your roster.");
        } else {
            for (Patient p : currentDoctor.getAssignedPatients()) {
                patientListView.getItems().add("ID: " + p.getId() + "  |  Name: " + p.getName() + "  |  Age: " + p.getAge() + "  |  Phone: " + p.getPhoneNumber());
            }
        }

        box.getChildren().addAll(title, new Separator(), patientListView);
        return box;
    }

    // PANEL 3: Appointments Schedule Management
    private VBox buildAppointmentsView() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(30));

        Text title = new Text("My Schedule & Bookings");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

        ListView<String> appListView = new ListView<>();
        refreshAppointmentsList(appListView);

        // Status Update Row Controls
        GridPane updateGrid = new GridPane();
        updateGrid.setHgap(10); updateGrid.setVgap(10);
        
        TextField idInputField = new TextField();
        idInputField.setPromptText("Enter Appointment ID");
        
        ComboBox<String> statusDropdown = new ComboBox<>();
        statusDropdown.getItems().addAll("Completed", "Cancelled", "Pending");
        statusDropdown.setValue("Completed");

        Button btnUpdateStatus = new Button("Update Selected Status");
        btnUpdateStatus.setStyle("-fx-background-color: #e67e22; -fx-text-fill: white; -fx-font-weight: bold;");
        Text statusMsg = new Text();

        updateGrid.add(new Label("Appointment ID:"), 0, 0); updateGrid.add(idInputField, 1, 0);
        updateGrid.add(new Label("Set Status:"), 0, 1); updateGrid.add(statusDropdown, 1, 1);
        updateGrid.add(btnUpdateStatus, 1, 2); updateGrid.add(statusMsg, 2, 2);

        btnUpdateStatus.setOnAction(e -> {
            String targetId = idInputField.getText();
            String chosenStatus = statusDropdown.getValue();
            Appointment targetApp = null;

            for (Appointment a : currentDoctor.getAppointments()) {
                if (a.getAppointmentID().equals(targetId)) {
                    targetApp = a;
                    break;
                }
            }

            if (targetApp != null) {
                targetApp.setStatus(chosenStatus);
                // Instantly sync back down to text storage database!
                FileManager.saveAppointments(system.getAllAppointments());
                statusMsg.setText("Status successfully altered!");
                statusMsg.setStyle("-fx-fill: #2ecc71;");
                refreshAppointmentsList(appListView);
                idInputField.clear();
            } else {
                statusMsg.setText("ID error! Record not found.");
                statusMsg.setStyle("-fx-fill: #c0392b;");
            }
        });

        box.getChildren().addAll(title, new Separator(), appListView, new Label("Modify Appointment Record Status:"), updateGrid);
        return box;
    }

    private void refreshAppointmentsList(ListView<String> listView) {
        listView.getItems().clear();
        if (currentDoctor.getAppointments().isEmpty()) {
            listView.getItems().add("Your booking itinerary is empty.");
        } else {
            for (Appointment a : currentDoctor.getAppointments()) {
                listView.getItems().add("AppID: " + a.getAppointmentID() + "  |  Date: " + a.getDate() + "  |  Time: " + a.getTime() + "  |  Status: " + a.getStatus());
            }
        }
    }
}

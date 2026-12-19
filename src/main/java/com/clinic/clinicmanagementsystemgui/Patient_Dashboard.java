package com.clinic.clinicmanagementsystemgui;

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

public class Patient_Dashboard {

    private Stage stage;
    private HospitalSystem system;
    private Patient currentPatient;

    public Patient_Dashboard(Stage stage, HospitalSystem system, Patient patient) {
        this.stage = stage;
        this.system = system;
        this.currentPatient = patient;
    }

    public void show() {
        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: #f4f6f9;");

        // ==========================================
        // SIDEBAR NAVIGATION (Dark Slate Green theme for Patients)
        // ==========================================
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(220);
        sidebar.setStyle("-fx-background-color: #27ae60;"); // Fresh Green theme
        sidebar.setAlignment(Pos.TOP_CENTER);

        Text sidebarTitle = new Text(currentPatient.getName().toUpperCase() + " (PORTAL)");
        sidebarTitle.setFont(Font.font("Segoe UI", FontWeight.BOLD, 14));
        sidebarTitle.setStyle("-fx-fill: white;");

        Button btnProfile = createNavButton("My Medical Profile");
        Button btnMyAppointments = createNavButton("My Appointments");
        Button btnBookApp = createNavButton("Book Appointment"); // This will trigger Screen 5!
        Button btnLogout = new Button("Logout");
        btnLogout.setPrefWidth(180);
        btnLogout.setPrefHeight(35);
        btnLogout.setStyle("-fx-background-color: #c0392b; -fx-text-fill: white; -fx-font-weight: bold; -fx-cursor: hand;");

        sidebar.getChildren().addAll(sidebarTitle, new Separator(), btnProfile, btnMyAppointments, btnBookApp, btnLogout);
        mainLayout.setLeft(sidebar);

        // Default Central Workspace Landing View
        VBox workspace = new VBox(20);
        workspace.setPadding(new Insets(30));
        workspace.setAlignment(Pos.CENTER);
        Text welcomeText = new Text("Welcome to your Patient Medical Portal, " + currentPatient.getName() + ".\nUse the sidebar to view files or request clinic scheduling.");
        welcomeText.setFont(Font.font("Segoe UI", 15));
        welcomeText.setStyle("-fx-fill: #7f8c8d; -fx-text-alignment: center;");
        workspace.getChildren().add(welcomeText);
        mainLayout.setCenter(workspace);

        // ==========================================
        // NAVIGATION BUTTON ACTIONS
        // ==========================================
        btnProfile.setOnAction(e -> mainLayout.setCenter(buildProfileView()));
        btnMyAppointments.setOnAction(e -> mainLayout.setCenter(buildAppointmentsView()));
        
        // TRIGGERS SCREEN 5: Dynamic Form interface inside the center workspace node
        btnBookApp.setOnAction(e -> mainLayout.setCenter(buildBookingFormView()));

        btnLogout.setOnAction(e -> {
            Login_Window loginWin = new Login_Window();
            loginWin.start(stage);
        });

        Scene scene = new Scene(mainLayout, 850, 550);
        stage.setScene(scene);
        stage.centerOnScreen();
    }

    private Button createNavButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(180);
        btn.setPrefHeight(35);
        btn.setStyle("-fx-background-color: #219150; -fx-text-fill: white; -fx-font-size: 13px; -fx-cursor: hand;");
        return btn;
    }

    // PANEL 1: Personal Demographic & File Medical Info
    private VBox buildProfileView() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(30));

        Text title = new Text("My Medical Registry File");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

        GridPane grid = new GridPane();
        grid.setHgap(20); grid.setVgap(15);
        grid.setStyle("-fx-background-color: white; -fx-padding: 20; -fx-background-radius: 10;");

        grid.add(new Label("Patient ID Reference:"), 0, 0); grid.add(new Label(currentPatient.getId()), 1, 0);
        grid.add(new Label("Registered Full Name:"), 0, 1); grid.add(new Label(currentPatient.getName()), 1, 1);
        grid.add(new Label("Age:"), 0, 2); grid.add(new Label(String.valueOf(currentPatient.getAge())), 1, 2);
        grid.add(new Label("Gender Specification:"), 0, 3); grid.add(new Label(currentPatient.getGender()), 1, 3);
        grid.add(new Label("Contact Number:"), 0, 4); grid.add(new Label(currentPatient.getPhoneNumber()), 1, 4);

        box.getChildren().addAll(title, new Separator(), grid);
        return box;
    }

    // PANEL 2: Personal Scheduled Appointments Check
    private VBox buildAppointmentsView() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(30));

        Text title = new Text("My Upcoming Consultations");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

        ListView<String> appListView = new ListView<>();
        
        // Filter appointments in system that belong strictly to this patient's ID
        boolean found = false;
        for (Appointment a : system.getAllAppointments()) {
            if (a.getPatientID().equals(currentPatient.getId())) {
                appListView.getItems().add("Appointment ID: " + a.getAppointmentID() + 
                                           "  |  Date: " + a.getDate() + 
                                           "  |  Time Slot: " + a.getTime() + 
                                           "  |  Status Tracking: " + a.getStatus());
                found = true;
            }
        }

        if (!found) {
            appListView.getItems().add("You have no active appointment bookings registered under your file.");
        }

        box.getChildren().addAll(title, new Separator(), appListView);
        return box;
    }

    // ==========================================
    // SCREEN 5: THE APPOINTMENT BOOKING INTERFACE FORM
    // ==========================================
    private VBox buildBookingFormView() {
        VBox box = new VBox(15);
        box.setPadding(new Insets(30));

        Text title = new Text("Request a Consultation Appointment Slot");
        title.setFont(Font.font("Segoe UI", FontWeight.BOLD, 22));

        GridPane grid = new GridPane();
        grid.setHgap(15); grid.setVgap(15);

        // Doctor Selection Combo Dropdown Menu
        ComboBox<String> doctorComboBox = new ComboBox<>();
        for (Doctor d : system.getAllDoctors()) {
            doctorComboBox.getItems().add(d.getId() + " - Dr. " + d.getName() + " (" + d.getSpecialization() + ")");
        }
        if(!system.getAllDoctors().isEmpty()) { doctorComboBox.setValue(doctorComboBox.getItems().get(0)); }

        DatePicker datePicker = new DatePicker();
        TextField timeTextField = new TextField();
        timeTextField.setPromptText("e.g., 12:30 PM");

        grid.add(new Label("Select Physician Specialist:"), 0, 0); grid.add(doctorComboBox, 1, 0);
        grid.add(new Label("Choose Appointment Date:"), 0, 1); grid.add(datePicker, 1, 1);
        grid.add(new Label("Specify Preferred Time:"), 0, 2); grid.add(timeTextField, 1, 2);

        Button btnSubmitBooking = new Button("Confirm Appointment Booking");
        btnSubmitBooking.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 15 8 15;");
        Text statusMsg = new Text();

        btnSubmitBooking.setOnAction(evt -> {
            if (datePicker.getValue() == null || timeTextField.getText().isEmpty() || doctorComboBox.getValue() == null) {
                statusMsg.setText("Error: Missing appointment metrics!");
                statusMsg.setStyle("-fx-fill: #c0392b;");
                return;
            }

            // 1. Extract selected doctor's raw ID string from the dropdown choice
            String selectedDocInfo = doctorComboBox.getValue();
            String docId = selectedDocInfo.split(" - ")[0];

            // 2. Format inputs into clean Strings
            String dateString = datePicker.getValue().toString();
            String timeString = timeTextField.getText();

            // 3. Call your exact backend business logic method!
            // Signature matches: scheduleAppointment(String pId, String dId, String date, String time)
            system.scheduleAppointment(currentPatient.getId(), docId, dateString, timeString);

            // 4. Update the visual success status message
            statusMsg.setText("Success! Appointment requested and synced to storage.");
            statusMsg.setStyle("-fx-fill: #27ae60;");

            // 5. Clear the form fields for the next entries
            timeTextField.clear();
            datePicker.setValue(null);
        });

        box.getChildren().addAll(title, new Separator(), grid, btnSubmitBooking, statusMsg);
        return box;
    }
}



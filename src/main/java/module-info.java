module com.clinic.clinicmanagementsystemgui {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.clinic.clinicmanagementsystemgui to javafx.fxml;
    exports com.clinic.clinicmanagementsystemgui;
}

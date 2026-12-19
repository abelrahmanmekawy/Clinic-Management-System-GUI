# Clinic Management System (JavaFX GUI)

A desktop clinic management application built with **Java** and **JavaFX**. It has separate dashboards for admins, doctors and patients, and it stores all data in simple text files, so no database is needed.

The project started as a console application and was upgraded to a graphical interface.

## Features

### Login
- One login window for all three roles (Admin, Doctor, Patient)
- Checks the username and password against the stored records
- Shows an error message for empty fields or wrong details

### Admin
- Add a new doctor (name, username, password, phone, specialization, department)
- Register a new patient (name, username, password, phone, age, gender)
- View clinic statistics: total doctors, patients and appointments

### Doctor
- View their own profile (ID, name, specialization, department, phone)
- See the patients assigned to them
- See their appointments and update an appointment's status (for example Completed or Cancelled)

### Patient
- View their medical profile (ID, name, age, gender, phone)
- See their appointments
- Book an appointment by choosing a doctor, a date and a time

## Tech stack

| Part | Technology |
|------|------------|
| Language | Java 11 |
| UI | JavaFX 13 (controls and FXML) |
| Build tool | Maven |
| Storage | Plain text files (`.txt`) |
| Concepts | OOP: inheritance, encapsulation, classes for each role |

## Project structure

```
ClinicManagementSystemGUI/
├── pom.xml
├── admins.txt
├── doctors.txt
├── patients.txt
├── appointments.txt
└── src/main/
    ├── java/
    │   ├── module-info.java
    │   └── com/clinic/clinicmanagementsystemgui/
    │       ├── Login_Window.java      # Application entry point (GUI)
    │       ├── Admin_Dashboard.java
    │       ├── Doctor_Dashboard.java
    │       ├── Patient_Dashboard.java
    │       ├── HospitalSystem.java    # Core logic: login, add, assign, schedule
    │       ├── FileManager.java       # Reads and writes the .txt files
    │       ├── Users.java             # Base class for all users
    │       ├── Admin.java
    │       ├── Doctor.java
    │       ├── Patient.java
    │       ├── Appointment.java
    │       └── Main.java              # Original console version
    └── resources/
        └── com/clinic/clinicmanagementsystemgui/
            ├── primary.fxml
            └── secondary.fxml
```

## How it works

- `Users` is the base class. `Admin`, `Doctor` and `Patient` extend it.
- `HospitalSystem` holds the main logic, such as logging in, adding doctors and patients, assigning a patient to a doctor and scheduling appointments.
- `FileManager` loads the records from the `.txt` files when the app starts and saves them again after every change.
- Each role has its own dashboard class that builds the screen with JavaFX.

## Getting started

### Requirements
- JDK 11 or newer
- Maven (NetBeans, IntelliJ and VS Code can all run Maven projects)

### Run from the command line
```bash
git clone https://github.com/abelrahmanmekawy/Clinic-Management-System-GUI.git
cd Clinic-Management-System-GUI
mvn clean javafx:run
```

Run the command from the project folder (where `pom.xml` is), because the app reads the `.txt` data files from there.

### Run from an IDE
1. Open the folder as a Maven project.
2. Run the class `Login_Window`, or run the Maven goal `javafx:run`.

## Data files

The `.txt` files hold sample data so you can try the app straight away. Each line is one record, with values separated by commas.

| File | Format |
|------|--------|
| `admins.txt` | `id,name,username,password` |
| `doctors.txt` | `id,name,username,password,phone,specialization,department` |
| `patients.txt` | `id,name,username,password,phone,age,gender,assignedDoctorId` |
| `appointments.txt` | `id,patientId,doctorId,date,time,status` |

The sample accounts in these files are for testing only.

## Limitations and ideas for later

- Passwords are stored as plain text. A real system should hash them.
- Data is stored in text files. A database such as SQLite or MySQL would be more reliable.
- Input checks are basic (for example, the appointment time is free text).
- Possible additions: edit or delete records, search, and a calendar view for appointments.

## Author

Abdelrahman Mekawy, Computer Engineering student at AASTMT.

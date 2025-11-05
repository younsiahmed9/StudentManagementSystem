package gui;

import manage.StudentService;
import model.Student;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Optional;

public class MainController {

    private final StudentService studentService = new StudentService();
    private final ObservableList<Student> students = FXCollections.observableArrayList();

    @FXML private TableView<Student> studentsTable;
    @FXML private TableColumn<Student, Integer> idColumn;
    @FXML private TableColumn<Student, String> nameColumn;
    @FXML private TableColumn<Student, String> emailColumn;
    @FXML private TableColumn<Student, String> courseColumn;
    @FXML private TableColumn<Student, Integer> semesterColumn;
    @FXML private TableColumn<Student, Double> gpaColumn;

    @FXML private TextField nameField;
    @FXML private TextField emailField;
    @FXML private TextField courseField;
    @FXML private TextField semesterField;
    @FXML private TextField gpaField;
    @FXML private Button addButton;
    @FXML private Button updateButton;
    @FXML private Button deleteButton;
    @FXML private Button clearButton;

    @FXML
    public void initialize() {
        setupTableColumns();
        loadStudents();
        setupTableSelection();
        updateButton.setDisable(true);
        deleteButton.setDisable(true);
    }

    private void setupTableColumns() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));
        courseColumn.setCellValueFactory(new PropertyValueFactory<>("course"));
        semesterColumn.setCellValueFactory(new PropertyValueFactory<>("semester"));
        gpaColumn.setCellValueFactory(new PropertyValueFactory<>("gpa"));

        studentsTable.setItems(students);
    }

    private void loadStudents() {
        students.clear();
        students.addAll(studentService.getAllStudents());
    }

    private void setupTableSelection() {
        studentsTable.getSelectionModel().selectedItemProperty().addListener(
                (observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        fillFormWithStudent(newValue);
                        updateButton.setDisable(false);
                        deleteButton.setDisable(false);
                        addButton.setDisable(true);
                    } else {
                        clearForm();
                        updateButton.setDisable(true);
                        deleteButton.setDisable(true);
                        addButton.setDisable(false);
                    }
                }
        );
    }

    private void fillFormWithStudent(Student student) {
        nameField.setText(student.getName());
        emailField.setText(student.getEmail());
        courseField.setText(student.getCourse());
        semesterField.setText(String.valueOf(student.getSemester()));
        gpaField.setText(String.valueOf(student.getGpa()));
    }

    @FXML
    private void handleAddStudent() {
        try {
            String name = nameField.getText();
            String email = emailField.getText();
            String course = courseField.getText();
            int semester = Integer.parseInt(semesterField.getText());
            double gpa = Double.parseDouble(gpaField.getText());

            Student newStudent = studentService.createStudent(name, email, course, semester, gpa);
            students.add(newStudent);
            clearForm();
            showAlert("Success", "Student added successfully!", Alert.AlertType.INFORMATION);
        } catch (Exception e) {
            showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    @FXML
    private void handleUpdateStudent() {
        Student selectedStudent = studentsTable.getSelectionModel().getSelectedItem();
        if (selectedStudent != null) {
            try {
                String name = nameField.getText();
                String email = emailField.getText();
                String course = courseField.getText();
                int semester = Integer.parseInt(semesterField.getText());
                double gpa = Double.parseDouble(gpaField.getText());

                boolean updated = studentService.updateStudent(
                        selectedStudent.getId(), name, email, course, semester, gpa
                );

                if (updated) {
                    loadStudents(); // Refresh table
                    clearForm();
                    showAlert("Success", "Student updated successfully!", Alert.AlertType.INFORMATION);
                }
            } catch (Exception e) {
                showAlert("Error", e.getMessage(), Alert.AlertType.ERROR);
            }
        }
    }

    @FXML
    private void handleDeleteStudent() {
        Student selectedStudent = studentsTable.getSelectionModel().getSelectedItem();
        if (selectedStudent != null) {
            Alert confirmation = new Alert(Alert.AlertType.CONFIRMATION);
            confirmation.setTitle("Confirm Delete");
            confirmation.setHeaderText("Delete Student");
            confirmation.setContentText("Are you sure you want to delete " + selectedStudent.getName() + "?");

            Optional<ButtonType> result = confirmation.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                boolean deleted = studentService.deleteStudent(selectedStudent.getId());
                if (deleted) {
                    students.remove(selectedStudent);
                    clearForm();
                    showAlert("Success", "Student deleted successfully!", Alert.AlertType.INFORMATION);
                }
            }
        }
    }

    @FXML
    private void handleClearForm() {
        clearForm();
        studentsTable.getSelectionModel().clearSelection();
    }

    private void clearForm() {
        nameField.clear();
        emailField.clear();
        courseField.clear();
        semesterField.clear();
        gpaField.clear();
        updateButton.setDisable(true);
        deleteButton.setDisable(true);
        addButton.setDisable(false);
    }

    private void showAlert(String title, String message, Alert.AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
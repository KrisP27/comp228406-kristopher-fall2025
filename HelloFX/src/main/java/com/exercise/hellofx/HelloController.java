package com.exercise.hellofx;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;

public class HelloController {

    @FXML private TextField nameField;
    @FXML private TextField addressField;
    @FXML private TextField provinceField;
    @FXML private TextField cityField;
    @FXML private TextField postalField;
    @FXML private TextField phoneField;
    @FXML private TextField emailField;

    @FXML private RadioButton computerButton;
    @FXML private RadioButton businessButton;

    @FXML private CheckBox councilBox;
    @FXML private CheckBox volunteerBox;

    @FXML private ComboBox<String> courseCombo;
    @FXML private ListView<String> courseList;

    @FXML private Button displayButton;
    @FXML private TextArea outputArea;

    @FXML
    public void initialize() {

        ToggleGroup toggleGroup = new ToggleGroup();
        computerButton.setToggleGroup(toggleGroup);
        businessButton.setToggleGroup(toggleGroup);

        var computerCourses =  FXCollections.observableArrayList("Java", "C++", "HTML");
        var businessCourses =  FXCollections.observableArrayList("Accounting", "Marketing", "Leadership");

        computerButton.setOnAction(_ -> courseCombo.setItems(computerCourses));
        businessButton.setOnAction(_ -> courseCombo.setItems(businessCourses));

        courseCombo.setOnAction(_ -> {
            String c = courseCombo.getValue();
            if (c != null && !courseList.getItems().contains(c)) {
                courseList.getItems().add(c);
            }
        });

        displayButton.setOnAction(_ -> showDetails(toggleGroup));
    }

    private void showDetails(ToggleGroup toggleGroup) {

        StringBuilder sb = new StringBuilder();

        sb.append("Name: ").append(nameField.getText()).append("\n");
        sb.append("Address: ").append(addressField.getText()).append("\n");
        sb.append("Province: ").append(provinceField.getText()).append("\n");
        sb.append("City: ").append(cityField.getText()).append("\n");
        sb.append("Postal Code: ").append(postalField.getText()).append("\n");
        sb.append("Phone Number: ").append(phoneField.getText()).append("\n");
        sb.append("Email: ").append(emailField.getText()).append("\n");

        if (toggleGroup.getSelectedToggle() != null) {
            sb.append("Major: ").append(((RadioButton) toggleGroup.getSelectedToggle()).getText()).append("\n");
        }

        sb.append("Courses: ").append(courseList.getItems()).append("\n");

        sb.append("Activities: ");
        if (councilBox.isSelected()) {
            sb.append("Student Council ");
        }

        if (volunteerBox.isSelected()) {
            sb.append("Volunteer Work ");
        }

        outputArea.setText(sb.toString());
    }

}

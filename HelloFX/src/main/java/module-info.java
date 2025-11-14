module com.exercise.hellofx {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.exercise.hellofx to javafx.fxml;
    exports com.exercise.hellofx;
}
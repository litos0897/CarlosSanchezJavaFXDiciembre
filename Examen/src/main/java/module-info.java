module edu.rico.tutorialclase.examen {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.rico.tutorialclase.examen to javafx.fxml;
    opens edu.rico.tutorialclase.examen.controllers to javafx.fxml;

    exports edu.rico.tutorialclase.examen;
}
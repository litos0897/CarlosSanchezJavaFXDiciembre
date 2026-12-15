module edu.rico.tutorialclase.examen {
    requires javafx.controls;
    requires javafx.fxml;


    opens edu.rico.tutorialclase.examen to javafx.fxml;
    exports edu.rico.tutorialclase.examen;
}
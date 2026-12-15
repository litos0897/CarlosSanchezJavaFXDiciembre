package edu.rico.tutorialclase.examen;

import edu.rico.tutorialclase.examen.controllers.MainLayoutController;
import edu.rico.tutorialclase.examen.navigation.NavigationManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/edu/rico/tutorialclase/examen/controllers/MainLayoutCOntroller/"));
        BorderPane raiz = loader.load();

        MainLayoutController mainController = loader.getController();
        mainController


    }
}

public static void main(String[] args) {
}

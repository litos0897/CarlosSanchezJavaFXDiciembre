package edu.rico.tutorialclase.examen;

import edu.rico.tutorialclase.examen.controllers.MainLayoutController;
import edu.rico.tutorialclase.examen.navigation.NavigationManager;
import edu.rico.tutorialclase.examen.navigation.ViewType;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("/edu/rico/tutorialclase/examen/controllers/MainLayoutCOntroller/"));
        BorderPane raiz = loader.load();

        MainLayoutController mainController = loader.getController();
        NavigationManager manager = new NavigationManager(raiz, stage);
        mainController.setNavigationManager(manager);

        manager.navegarA(ViewType.LOGIN);
        
        Scene scene = new Scene(raiz, 400, 600);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
    }
}

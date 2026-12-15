package edu.rico.tutorialclase.examen.navigation;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.net.URL;

public class NavigationManager {

    private BorderPane layoutPrincipal;
    private Stage stage;

    public NavigationManager(BorderPane layoutPrincipal, Stage stage) {
        this.layoutPrincipal = layoutPrincipal;
        this.stage = stage;
    }

    private void navegarA(ViewType destino) {
        URL url = NavigationManager.class.getResource(destino.getRutaFXML());

        try {
            FXMLLoader loader = new FXMLLoader(url);
            Parent nuevaVista = loader.load();

            Object controlador=loader.getController();
            if(controlador instanceof NavigationAware aware){
                aware.setNavigationManager(this);
            }

            layoutPrincipal.setCenter(nuevaVista);
            stage.setTitle(destino.getTitulo());


        }catch (Exception e){
            System.out.println("ERROR: "+e);
        }
    }
}

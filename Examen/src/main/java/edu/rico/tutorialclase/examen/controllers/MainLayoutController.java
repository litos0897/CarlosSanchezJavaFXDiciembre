package edu.rico.tutorialclase.examen.controllers;

import edu.rico.tutorialclase.examen.navigation.NavigationAware;
import edu.rico.tutorialclase.examen.navigation.NavigationManager;
import javafx.scene.layout.BorderPane;

public class MainLayoutController implements NavigationAware {

    private NavigationManager navigationManager;

    private BorderPane layoutPrincipal;

    public MainLayoutController(BorderPane layoutPrincipal) {
        this.layoutPrincipal = layoutPrincipal;
    }

    @Override
    public void setNavigationManager(NavigationManager manager){
        this.navigationManager=manager;
    }
}

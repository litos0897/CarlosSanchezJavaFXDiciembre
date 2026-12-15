package edu.rico.tutorialclase.examen.controllers;

import edu.rico.tutorialclase.examen.navigation.NavigationAware;
import edu.rico.tutorialclase.examen.navigation.NavigationManager;
import javafx.fxml.FXML;

public class BienvenidaController implements NavigationAware {

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager){
        this.navigationManager=manager;
    }


}

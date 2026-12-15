package edu.rico.tutorialclase.examen.controllers;

import edu.rico.tutorialclase.examen.navigation.NavigationAware;
import edu.rico.tutorialclase.examen.navigation.NavigationManager;
import edu.rico.tutorialclase.examen.navigation.ViewType;
import javafx.fxml.FXML;

import static edu.rico.tutorialclase.examen.navigation.ViewType.BIENVENIDO;

public class LoginController implements NavigationAware {

    private NavigationManager navigationManager;

    @Override
    public void setNavigationManager(NavigationManager manager){
        this.navigationManager=manager;
    }

    @FXML
    private void onEntrar(){
        navigationManager.navegarA(ViewType BIENVENIDO);


    }

}

package edu.rico.tutorialclase.examen.navigation;

public enum ViewType {

    LOGIN("login-view.fxml", "Login"),
    BIENVENIDA("bienvenida-view.fxml", "Bienvenida");

    private final String BASE_VISTAS="/edu/rico/tutorialclase/examen/views/";

    ViewType(String archivoFXML, String bienvenida) {
        this.archivoFXML = archivoFXML;
    }

    private String archivoFXML;


    public String getRutaFXML(){
        return BASE_VISTAS+archivoFXML;

    }

}

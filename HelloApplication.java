package com.clase.juegonuevo;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

//Clase principal que configura y muestra la ventana del juego.
public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) {
        //Crea el controlador que inicializa todo el juego.
        Control control = new Control();

        //Obtiene la vista principal desde el controlador.
        Scene scene = new Scene(control.getView());
        stage.setTitle("Juego de los 3 dados");
        stage.setScene(scene);

        //Establece la ventana en pantalla completa.
        stage.setFullScreen(true);

        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
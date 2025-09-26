package com.clase.juegonuevo;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

//Panel que muestra la información de un solo jugador.
public class JugadorUI extends VBox {

    //Guarda la referencia al objeto jugador.
    private Jugador jugador;
    //Etiquetas para mostrar el nombre y los puntos.
    private Label nombreLabel;
    private Label puntosLabel;

    public JugadorUI(Jugador jugador) {
        this.jugador = jugador;

        nombreLabel = new Label(jugador.getNombre());
        puntosLabel = new Label("Puntos: 0");

        //Estilo único y permanente para el panel del jugador.
        this.setSpacing(5);
        this.setStyle("-fx-alignment: center; -fx-padding: 10; " +
                "-fx-border-color: lightgray; -fx-border-width: 1; -fx-background-color: #FF9933;");

        nombreLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        puntosLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: #333;");

        this.getChildren().addAll(nombreLabel, puntosLabel);
    }

    //Actualiza el texto de los puntos en la pantalla.
    public void actualizar() {
        puntosLabel.setText("Puntos: " + jugador.getPuntos());
    }
}
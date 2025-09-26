package com.clase.juegonuevo;

import javafx.scene.layout.BorderPane;

//Clase que construye la interfaz gráfica principal del juego.
public class JuegoUI extends BorderPane {

    //Define las 4 áreas para la información de cada jugador.
    private JugadorUI ui1, ui2, ui3, ui4;
    //Define el área central con los dados y el botón.
    private CentroTablero centroTablero;

    //Constructor que organiza la ventana.
    public JuegoUI(Jugador j1, Jugador j2, Jugador j3, Jugador j4, JuegoDados juegoDados) {
        ui1 = new JugadorUI(j1);
        ui2 = new JugadorUI(j2);
        ui3 = new JugadorUI(j3);
        ui4 = new JugadorUI(j4);

        centroTablero = new CentroTablero(juegoDados);

        //Posiciona cada componente en la ventana.
        this.setTop(ui1);
        this.setBottom(ui2);
        this.setLeft(ui3);
        this.setRight(ui4);
        this.setCenter(centroTablero);
    }

    //Actualiza los puntos de todos los jugadores en pantalla.
    public void refrescarPuntuaciones() {
        ui1.actualizar();
        ui2.actualizar();
        ui3.actualizar();
        ui4.actualizar();
    }

    //Devuelve el panel central.
    public CentroTablero getCentroTablero() {
        return centroTablero;
    }
}
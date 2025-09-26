package com.clase.juegonuevo;

import javafx.scene.Parent;

//Clase que conecta la lógica del juego con la interfaz de usuario.
public class Control {
    //Guarda la instancia de la lógica del juego.
    private ControlJuego controlJuego;
    //Guarda la instancia de la interfaz de usuario.
    private JuegoUI juegoUI;

    public Control() {
        this.controlJuego = new ControlJuego();

        //Crea la UI pasándole los jugadores desde la lógica.
        this.juegoUI = new JuegoUI(
                controlJuego.getJugador1(),
                controlJuego.getJugador2(),
                controlJuego.getJugador3(),
                controlJuego.getJugador4(),
                controlJuego.getJuegoDados()
        );

        //Asigna la acción al botón de lanzar.
        juegoUI.getCentroTablero().getLanzarButton().setOnAction(event -> realizarTurno());
        //Actualiza la UI al estado inicial.
        actualizarUI();
    }

    //Ejecuta las acciones de un turno.
    private void realizarTurno() {
        if (controlJuego.isJuegoTerminado()) {
            return;
        }
        controlJuego.jugarTurno();
        actualizarUI();
        if (controlJuego.isJuegoTerminado()) {
            finalizarJuego();
        }
    }

    //Sincroniza la UI con los datos del juego.
    private void actualizarUI() {
        JuegoDados dados = controlJuego.getJuegoDados();
        CentroTablero centro = juegoUI.getCentroTablero();

        centro.actualizarDados(dados.getValorDado1(), dados.getValorDado2(), dados.getValorDado3());

        String textoRonda = "Ronda: " + controlJuego.getRondaActual() + " de 3";
        String textoJugador = "Turno de: " + controlJuego.getJugadorActual().getNombre();

        //Obtiene la suma de la tirada anterior.
        int ultimaSuma = controlJuego.getUltimaSuma();
        String textoTiradaAnterior = "";
        //Muestra la tirada anterior solo si ya se ha jugado al menos una vez.
        if (ultimaSuma > 0) {
            textoTiradaAnterior = " | Tirada anterior: " + ultimaSuma;
        }

        //Combina toda la información en la etiqueta central.
        centro.getResultadoLabel().setText(textoRonda + " - " + textoJugador + textoTiradaAnterior);

        juegoUI.refrescarPuntuaciones();
    }

    //Muestra el resultado final del juego.
    private void finalizarJuego() {
        Jugador ganador = controlJuego.getGanador();
        CentroTablero centro = juegoUI.getCentroTablero();

        centro.getResultadoLabel().setText("¡Juego Terminado! Ganador: " + ganador.getNombre() + " con " + ganador.getPuntos() + " puntos.");
        centro.getLanzarButton().setDisable(true);
    }

    //Devuelve el panel principal de la UI.
    public Parent getView() {
        return juegoUI;
    }
}
package com.clase.juegonuevo;

//Clase que maneja toda la lógica y reglas del juego.
public class ControlJuego {

    //Define los cuatro jugadores.
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador jugador3;
    private Jugador jugador4;

    //Motor para lanzar los dados.
    private JuegoDados juegoDados;
    //Índice para saber de quién es el turno.
    private int jugadorActualIndex;
    //Contador de la ronda actual.
    private int rondaActual;
    //Guarda el resultado de la última tirada.
    private int ultimaSuma = 0;
    //Constantes de las reglas del juego.
    private int turnosPorRonda;
    private int maxRondas;

    public ControlJuego() {
        this.jugador1 = new Jugador("Joselito");
        this.jugador2 = new Jugador("Pepe");
        this.jugador3 = new Jugador("Toño");
        this.jugador4 = new Jugador("Antonio");

        this.juegoDados = new JuegoDados();
        this.jugadorActualIndex = 0;
        this.rondaActual = 1;
        this.turnosPorRonda = 4;
        this.maxRondas = 3;
    }

    //Procesa el turno de un jugador.
    public void jugarTurno() {
        if (isJuegoTerminado()) {
            return;
        }

        Jugador jugadorActual = getJugadorActual();
        juegoDados.lanzar3Dados();
        int suma = juegoDados.suma3Dados();
        //Guarda la suma de la tirada actual.
        this.ultimaSuma = suma;
        jugadorActual.agregarPuntos(suma);

        //Avanza al siguiente jugador.
        jugadorActualIndex++;
        //Si es el último jugador, inicia la siguiente ronda.
        if (jugadorActualIndex >= turnosPorRonda) {
            jugadorActualIndex = 0;
            rondaActual++;
        }
    }

    //Devuelve el jugador que tiene el turno.
    public Jugador getJugadorActual() {
        switch (jugadorActualIndex) {
            case 0: return jugador1;
            case 1: return jugador2;
            case 2: return jugador3;
            case 3: return jugador4;
            default: return null;
        }
    }

    //Compara los puntos y devuelve al ganador.
    public Jugador getGanador() {
        if (!isJuegoTerminado()) {
            return null;
        }

        Jugador ganador = jugador1;
        if (jugador2.getPuntos() > ganador.getPuntos()) {
            ganador = jugador2;
        }
        if (jugador3.getPuntos() > ganador.getPuntos()) {
            ganador = jugador3;
        }
        if (jugador4.getPuntos() > ganador.getPuntos()) {
            ganador = jugador4;
        }
        return ganador;
    }

    //Métodos para obtener datos del juego.
    public Jugador getJugador1() { return jugador1; }
    public Jugador getJugador2() { return jugador2; }
    public Jugador getJugador3() { return jugador3; }
    public Jugador getJugador4() { return jugador4; }
    public JuegoDados getJuegoDados() { return juegoDados; }
    public int getRondaActual() { return rondaActual; }
    public int getJugadorActualIndex() { return jugadorActualIndex; }
    public int getUltimaSuma() { return ultimaSuma; }
    public boolean isJuegoTerminado() { return rondaActual > maxRondas; }
}
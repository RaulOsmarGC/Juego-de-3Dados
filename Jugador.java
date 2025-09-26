package com.clase.juegonuevo;

//Clase que representa a un jugador con su nombre y puntos.
public class Jugador {

    private String nombre;
    private int puntos;

    public Jugador(String nombre){
        this.nombre = nombre;
        this.puntos = 0;
    }

    //Métodos para obtener y modificar los datos del jugador.
    public String getNombre(){
        return nombre;
    }

    public int getPuntos() {
        return puntos;
    }

    public void agregarPuntos(int puntosNuevos){
        this.puntos += puntosNuevos;
    }
}
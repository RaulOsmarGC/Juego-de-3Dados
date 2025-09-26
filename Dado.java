package com.clase.juegonuevo;

import java.util.Random;

//Clase que representa la lógica de un dado.
public class Dado
{
    //Guarda el valor de la cara que salió.
    public int caraActual;

    public Dado()
    {
        lanzar();
    }

    //Genera un número aleatorio entre 1 y 6.
    public int lanzar(){
        Random rmd = new Random();
        caraActual = rmd.nextInt(6) + 1;
        return caraActual;
    }

    //Devuelve el valor actual del dado.
    public int getCaraActual(){
        return caraActual;
    }
}
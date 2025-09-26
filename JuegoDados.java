package com.clase.juegonuevo;

//Clase que contiene y gestiona los 3 dados del juego.
public class JuegoDados
{
    //Crea 3 objetos de la clase Dado.
    private Dado d1;
    private Dado d2;
    private Dado d3;

    public JuegoDados()
    {
        d1 = new Dado();
        d2 = new Dado();
        d3 = new Dado();
    }

    //Lanza los tres dados para obtener nuevos valores.
    public void lanzar3Dados(){
        d1.lanzar();
        d2.lanzar();
        d3.lanzar();
    }

    //Suma los valores actuales de los tres dados.
    public int suma3Dados(){
        return d1.getCaraActual() + d2.getCaraActual() + d3.getCaraActual();
    }

    //Devuelve el valor individual del dado 1.
    public int getValorDado1(){
        return d1.getCaraActual();
    }

    //Devuelve el valor individual del dado 2.
    public int getValorDado2(){
        return d2.getCaraActual();
    }

    //Devuelve el valor individual del dado 3.
    public int getValorDado3(){
        return d3.getCaraActual();
    }
}
package com.clase.juegonuevo;

import javafx.scene.control.Label;
import javafx.scene.text.Font;

//Clase que representa la parte visual de un dado usando emojis.
public class DadoUI extends Label {
    //Código base para los emojis de las caras del dado.
    public int EMOJI_DADO = 9855;

    public DadoUI(){
        Font font = new Font("Arial", 80);
        //Usa un caracter Unicode para el emoji.
        String emoji = new String(Character.toChars(EMOJI_DADO + 1));
        setText(emoji);
        setFont(font);
    }

    //Cambia el emoji del dado según el valor obtenido.
    public void cambiarEmojis(int valor){
        String emoji = new String(Character.toChars(EMOJI_DADO + valor));
        setText(emoji);
    }
}
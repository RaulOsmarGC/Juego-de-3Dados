package com.clase.juegonuevo;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;

//Panel central de la UI con los dados y botones.
public class CentroTablero extends VBox {
    //Componentes visuales para los 3 dados.
    private DadoUI dadoUI1;
    private DadoUI dadoUI2;
    private DadoUI dadoUI3;
    //Botón para iniciar la tirada.
    private Button lanzar;
    //Etiqueta para mostrar resultados o mensajes.
    private Label resultadoLabel;

    public CentroTablero(JuegoDados juegoDados) {
        dadoUI1 = new DadoUI();
        dadoUI2 = new DadoUI();
        dadoUI3 = new DadoUI();

        resultadoLabel = new Label("¡Bienvenido! Lanza para empezar.");
        resultadoLabel.setFont(new Font("Arial", 20));

        lanzar = new Button("Lanzar Dados");
        lanzar.setFont(new Font("Arial", 16));

        //Contenedor para alinear los dados horizontalmente.
        HBox filaDados = new HBox(20, dadoUI1, dadoUI2, dadoUI3);
        filaDados.setAlignment(Pos.CENTER);

        //Configuración de este panel (VBox).
        this.setSpacing(20);
        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(resultadoLabel, filaDados, lanzar);
    }

    //Métodos para que el controlador acceda a los componentes.
    public Button getLanzarButton() {
        return lanzar;
    }

    public Label getResultadoLabel() {
        return resultadoLabel;
    }

    //Actualiza las imágenes de los dados.
    public void actualizarDados(int val1, int val2, int val3) {
        dadoUI1.cambiarEmojis(val1);
        dadoUI2.cambiarEmojis(val2);
        dadoUI3.cambiarEmojis(val3);
    }
}
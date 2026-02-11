package org.xiker.model;

import java.awt.Color;

/**
 * Clase que representa el modelo de datos para la aplicación de selección de
 * color RGB.
 * Almacena los valores de Rojo, Verde y Azul.
 * 
 * @author xiker
 */
public class ModeloRGB {

    /** Valor del componente Rojo (0-255). */
    private int rojo;

    /** Valor del componente Verde (0-255). */
    private int verde;

    /** Valor del componente Azul (0-255). */
    private int azul;

    /**
     * Constructor por defecto del modelo.
     * Inicializa los valores en 0, 0, 255 (Azul puro) según el requerimiento
     * inicial.
     */
    public ModeloRGB() {
        this.rojo = 0;
        this.verde = 0;
        this.azul = 255;
    }

    /**
     * Obtiene el valor del componente Rojo.
     * 
     * @return valor entre 0 y 255.
     */
    public int getRojo() {
        return rojo;
    }

    /**
     * Establece el valor del componente Rojo.
     * 
     * @param rojo valor entre 0 y 255.
     */
    public void setRojo(int rojo) {
        this.rojo = rojo;
    }

    /**
     * Obtiene el valor del componente Verde.
     * 
     * @return valor entre 0 y 255.
     */
    public int getVerde() {
        return verde;
    }

    /**
     * Establece el valor del componente Verde.
     * 
     * @param verde valor entre 0 y 255.
     */
    public void setVerde(int verde) {
        this.verde = verde;
    }

    /**
     * Obtiene el valor del componente Azul.
     * 
     * @return valor entre 0 y 255.
     */
    public int getAzul() {
        return azul;
    }

    /**
     * Establece el valor del componente Azul.
     * 
     * @param azul valor entre 0 y 255.
     */
    public void setAzul(int azul) {
        this.azul = azul;
    }

    /**
     * Genera un objeto Color de AWT basado en los valores actuales del modelo.
     * 
     * @return Objeto Color con los valores RGB actuales.
     */
    public Color getColor() {
        return new Color(rojo, verde, azul);
    }
}

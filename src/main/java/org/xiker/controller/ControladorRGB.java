package org.xiker.controller;

import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import org.xiker.model.ModeloRGB;
import org.xiker.view.VistaRGB;
import java.awt.Color;

/**
 * Clase Controlador que conecta la Vista y el Modelo.
 * Escucha los eventos de cambio en los Sliders y actualiza el Modelo y la
 * Vista.
 * 
 * @author xiker
 */
public class ControladorRGB implements ChangeListener {

    /** Referencia a la vista de la aplicación. */
    private VistaRGB vista;

    /** Referencia al modelo de datos. */
    private ModeloRGB modelo;

    /**
     * Constructor del Controlador.
     * Inicializa las referencias y agrega los listeners a los componentes de la
     * vista.
     * 
     * @param vista  Instancia de la clase VistaRGB.
     * @param modelo Instancia de la clase ModeloRGB.
     */
    public ControladorRGB(VistaRGB vista, ModeloRGB modelo) {
        this.vista = vista;
        this.modelo = modelo;

        // Añadir este controlador como ChangeListener a los sliders de la vista
        this.vista.getSliderRojo().addChangeListener(this);
        this.vista.getSliderVerde().addChangeListener(this);
        this.vista.getSliderAzul().addChangeListener(this);

        // Inicializar la vista con el estado inicial del modelo
        actualizarVista();
    }

    /**
     * Método invocado cuando el estado de algún slider cambia.
     * Obtiene los valores de la vista, actualiza el modelo y refresca la vista.
     * 
     * @param e El evento de cambio.
     */
    @Override
    public void stateChanged(ChangeEvent e) {
        // Obtener valores actuales de la vista
        int r = vista.getSliderRojo().getValue();
        int g = vista.getSliderVerde().getValue();
        int b = vista.getSliderAzul().getValue();

        // Actualizar el modelo
        modelo.setRojo(r);
        modelo.setVerde(g);
        modelo.setAzul(b);

        // Actualizar la vista con el color resultante del modelo
        actualizarVista();
    }

    /**
     * Método auxiliar para actualizar el panel de color en la vista
     * basándose en el estado actual del modelo.
     */
    private void actualizarVista() {
        Color colorActual = modelo.getColor();
        vista.actualizarPanelColor(colorActual);
    }
}

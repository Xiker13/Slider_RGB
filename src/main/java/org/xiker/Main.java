package org.xiker;

import javax.swing.SwingUtilities;

import org.xiker.controller.ControladorRGB;
import org.xiker.model.ModeloRGB;
import org.xiker.view.VistaRGB;

/**
 * Clase principal que ejecuta la aplicación de selección de color RGB.
 * Inicializa y conecta el Modelo, la Vista y el Controlador.
 * 
 * @author xiker
 */
public class Main {

    /**
     * Punto de entrada de la aplicación.
     * 
     * @param args Argumentos de la línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        // Ejecutar la creación de la GUI en el hilo de despacho de eventos de Swing
        SwingUtilities.invokeLater(() -> {

            // 1. Instanciar el modelo (datos)
            ModeloRGB modelo = new ModeloRGB();

            // 2. Instanciar la vista (interfaz gráfica)
            VistaRGB vista = new VistaRGB();

            // 3. Instanciar el controlador (lógica de interacción)
            // El controlador se suscribe a los eventos de la vista y actualiza el modelo
            new ControladorRGB(vista, modelo);

            // 4. Mostrar la ventana
            vista.setVisible(true);
        });
    }
}
package org.xiker.view;

import javax.swing.*;

import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

/**
 * Clase que representa la vista de la aplicación.
 * Contiene los componentes Swing y la disposición gráfica.
 * 
 * @author xiker
 */
public class VistaRGB extends JFrame {

    /** Panel que muestra el color resultante. */
    private JPanel panelResultante;

    /** Slider para el componente Rojo. */
    private JSlider sliderRojo;

    /** Slider para el componente Verde. */
    private JSlider sliderVerde;

    /** Slider para el componente Azul. */
    private JSlider sliderAzul;

    /**
     * Constructor de la Vista.
     * Configura la ventana y todos los componentes visuales.
     */
    public VistaRGB() {
        super("Using Slider Controls");
        configurarVentana();
        inicializarComponentes();
    }

    /**
     * Configura las propiedades básicas de la ventana JFrame.
     */
    private void configurarVentana() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 450);
        setLocationRelativeTo(null); // Centrar en pantalla
    }

    /**
     * Inicializa y organiza los componentes en el panel principal.
     */
    private void inicializarComponentes() {
        // Panel Principal con padding y borde azul
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout(15, 15));
        panelPrincipal.setBackground(Color.WHITE);

        // Borde compuesto: margen externo + borde azul + padding interno
        panelPrincipal.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(10, 10, 10, 10),
                BorderFactory.createCompoundBorder(
                        new LineBorder(Color.BLUE, 2),
                        new EmptyBorder(15, 15, 15, 15))));

        // 1. Panel de visualización a color
        panelResultante = new JPanel();
        panelResultante.setBackground(Color.BLUE); // Color inicial por defecto (0, 0, 255)
        panelResultante.setPreferredSize(new Dimension(0, 100)); // Altura fija
        panelResultante.setOpaque(true);
        panelPrincipal.add(panelResultante, BorderLayout.NORTH);

        // 2. Panel de controles (Etiqueta + Sliders)
        JPanel panelControles = new JPanel();
        panelControles.setLayout(new BoxLayout(panelControles, BoxLayout.Y_AXIS));
        panelControles.setBackground(Color.WHITE);

        // Etiqueta de instrucción
        JLabel etiquetaInstruccion = new JLabel("Desplaza los sliders para cambiar el color");
        etiquetaInstruccion.setAlignmentX(Component.CENTER_ALIGNMENT);
        etiquetaInstruccion.setFont(new Font("Dialog", Font.PLAIN, 14));
        etiquetaInstruccion.setBorder(new EmptyBorder(0, 0, 20, 0));
        panelControles.add(etiquetaInstruccion);

        // Contenedor de Sliders (GridBagLayout para alineación precisa)
        JPanel contenedorSliders = new JPanel(new GridBagLayout());
        contenedorSliders.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Crear e inicializar Sliders
        sliderRojo = crearSliderConfigurado(0);
        agregarFilaSlider(contenedorSliders, "Rojo:", sliderRojo, gbc, 0);

        sliderVerde = crearSliderConfigurado(0);
        agregarFilaSlider(contenedorSliders, "Verde:", sliderVerde, gbc, 1);

        sliderAzul = crearSliderConfigurado(255);
        agregarFilaSlider(contenedorSliders, "Azul:", sliderAzul, gbc, 2);

        panelControles.add(contenedorSliders);
        panelPrincipal.add(panelControles, BorderLayout.CENTER);

        add(panelPrincipal);
    }

    /**
     * Crea un JSlider configurado con los parámetros específicos de la aplicación.
     * Rango 0-255, Ticks Mayores 85, Ticks Menores 17.
     * 
     * @param valorInicial Valor inicial del slider.
     * @return Instancia configurada de JSlider.
     */
    private JSlider crearSliderConfigurado(int valorInicial) {
        JSlider slider = new JSlider(0, 255, valorInicial);
        slider.setMajorTickSpacing(85);
        slider.setMinorTickSpacing(17);
        slider.setPaintTicks(true);
        slider.setPaintLabels(true);
        slider.setBackground(Color.WHITE);
        return slider;
    }

    /**
     * Método auxiliar para agregar una fila con una etiqueta y un slider al
     * contenedor.
     * 
     * @param contenedor    Panel contenedor.
     * @param textoEtiqueta Texto de la etiqueta (ej: "Rojo:").
     * @param slider        Componente JSlider a agregar.
     * @param gbc           Restricciones GridBag actuales.
     * @param fila          Fila en la que se insertará.
     */
    private void agregarFilaSlider(JPanel contenedor, String textoEtiqueta, JSlider slider, GridBagConstraints gbc,
            int fila) {
        // Etiqueta
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.weightx = 0.1;
        JLabel etiqueta = new JLabel(textoEtiqueta);
        etiqueta.setFont(new Font("Dialog", Font.PLAIN, 14));
        contenedor.add(etiqueta, gbc);

        // Slider
        gbc.gridx = 1;
        gbc.gridy = fila;
        gbc.weightx = 0.9;
        contenedor.add(slider, gbc);
    }

    /**
     * Actualiza el color de fondo del panel superior.
     * 
     * @param c El nuevo color a mostrar.
     */
    public void actualizarPanelColor(Color c) {
        panelResultante.setBackground(c);
        panelResultante.repaint();
    }

    /**
     * Obtiene la referencia al JSlider del canal Rojo.
     * 
     * @return el slider rojo.
     */
    public JSlider getSliderRojo() {
        return sliderRojo;
    }

    /**
     * Obtiene la referencia al JSlider del canal Verde.
     * 
     * @return el slider verde.
     */
    public JSlider getSliderVerde() {
        return sliderVerde;
    }

    /**
     * Obtiene la referencia al JSlider del canal Azul.
     * 
     * @return el slider azul.
     */
    public JSlider getSliderAzul() {
        return sliderAzul;
    }
}

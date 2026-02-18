package org.xiker.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import org.xiker.model.ModeloRGB;

import java.net.URL;
import java.util.ResourceBundle;

/**
 * JavaFX Controller for the RGB Slider application.
 */
public class ControladorRGB implements Initializable {

    @FXML
    private Pane colorDisplay;

    @FXML
    private Slider redSlider;

    @FXML
    private Slider greenSlider;

    @FXML
    private Slider blueSlider;

    @FXML
    private Label redLabel;

    @FXML
    private Label greenLabel;

    @FXML
    private Label blueLabel;

    private ModeloRGB modelo;

    public ControladorRGB() {
        this.modelo = new ModeloRGB();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Initialize model with default values
        modelo.setRojo((int) redSlider.getValue());
        modelo.setVerde((int) greenSlider.getValue());
        modelo.setAzul((int) blueSlider.getValue());

        // Update initial view
        updateColorDisplay();
        updateLabels();

        // Add listeners to sliders
        redSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            modelo.setRojo(newValue.intValue());
            updateColorDisplay();
            redLabel.setText(String.valueOf(newValue.intValue()));
        });

        greenSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            modelo.setVerde(newValue.intValue());
            updateColorDisplay();
            greenLabel.setText(String.valueOf(newValue.intValue()));
        });

        blueSlider.valueProperty().addListener((observable, oldValue, newValue) -> {
            modelo.setAzul(newValue.intValue());
            updateColorDisplay();
            blueLabel.setText(String.valueOf(newValue.intValue()));
        });
    }

    private void updateColorDisplay() {
        Color color = Color.rgb(modelo.getRojo(), modelo.getVerde(), modelo.getAzul());
        // Use CSS binding for background color as Pane background is set via region
        // styles
        String hex = String.format("#%02X%02X%02X",
                (int) (color.getRed() * 255),
                (int) (color.getGreen() * 255),
                (int) (color.getBlue() * 255));

        colorDisplay.setStyle("-fx-background-color: " + hex + "; -fx-border-color: black; -fx-border-width: 2;");
    }

    private void updateLabels() {
        redLabel.setText(String.valueOf(modelo.getRojo()));
        greenLabel.setText(String.valueOf(modelo.getVerde()));
        blueLabel.setText(String.valueOf(modelo.getAzul()));
    }
}

package config.theme;

import java.awt.Color;
import java.awt.Font;

import config.theme.interfaces.Theme;

public class LightTheme implements Theme {

    @Override
    public Color getBackgroundColor() {
        // Un blanco grisáceo frío y limpio, evocando laboratorios o naves del futuro
        return new Color(241, 245, 249); // #F1F5F9
    }

    @Override
    public Color getTextColor() {
        // Un azul pizarra muy oscuro, más amable que el negro puro
        return new Color(15, 23, 42); // #0F172A
    }

    @Override
    public Color getButtonBackgroundColor() {
        // Índigo vibrante y eléctrico: tecnológico pero accesible (Friendly)
        return new Color(99, 102, 241); // #6366F1
    }

    @Override
    public Color getButtonTextColor() {
        // Blanco puro para máximo contraste
        return new Color(255, 255, 255); // #FFFFFF
    }

    @Override
    public Font getFont() {
        // Outfit es una tipografía geométrica, moderna y amigable
        return new Font("Outfit", Font.PLAIN, 14);
    }

    @Override
    public Color getLabelBackgroundColor() {
        // Fondo de etiqueta claro
        return new Color(241, 245, 249); // #F1F5F9
    }

    @Override
    public Color getLabelTextColor() {
        // Texto de etiqueta oscuro
        return new Color(15, 23, 42); // #0F172A
    }

    @Override
    public Color getTitleBackgroundColor() {
        // Fondo de título claro
        return new Color(241, 245, 249); // #F1F5F9
    }

    @Override
    public Color getTitleTextColor() {
        // Texto de título oscuro
        return new Color(15, 23, 42); // #0F172A
    }

    @Override
    public Color getInputBackgroundColor() {
        // Blanco puro para los inputs
        return new Color(255, 255, 255); // #FFFFFF
    }

    @Override
    public Color getInputTextColor() {
        // Texto de input oscuro
        return new Color(15, 23, 42); // #0F172A
    }

}

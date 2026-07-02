package config.theme;

import java.awt.Color;
import java.awt.Font;

import config.theme.interfaces.Theme;

public class DarkTheme implements Theme {

    @Override
    public Color getBackgroundColor() {
        // Un azul espacial profundo, evitando el negro puro que es muy agresivo
        return new Color(11, 17, 32); // #0B1120
    }

    @Override
    public Color getTextColor() {
        // Un blanco estelar suave
        return new Color(248, 250, 252); // #F8FAFC
    }

    @Override
    public Color getButtonBackgroundColor() {
        // Un índigo pastel luminoso, parece que brilla en la oscuridad (Neón suave)
        return new Color(129, 140, 248); // #818CF8
    }

    @Override
    public Color getButtonTextColor() {
        // Texto oscuro sobre el botón luminoso para leer sin esfuerzo
        return new Color(11, 17, 32); // #0B1120
    }

    @Override
    public Font getFont() {
        // Tipografía geométrica y moderna
        return new Font("Outfit", Font.PLAIN, 14);
    }

    @Override
    public Color getLabelBackgroundColor() {
        // Fondo de etiqueta oscuro
        return new Color(11, 17, 32); // #0B1120
    }

    @Override
    public Color getLabelTextColor() {
        // Texto de etiqueta blanco
        return new Color(248, 250, 252); // #F8FAFC
    }

    @Override
    public Color getTitleBackgroundColor() {
        // Fondo de título oscuro
        return new Color(11, 17, 32); // #0B1120
    }

    @Override
    public Color getTitleTextColor() {
        // Texto de título blanco
        return new Color(248, 250, 252); // #F8FAFC
    }

    @Override
    public Color getInputBackgroundColor() {
        // Un azul espacial un poco más claro que el fondo
        return new Color(30, 41, 59); // #1E293B
    }

    @Override
    public Color getInputTextColor() {
        // Texto blanco
        return new Color(248, 250, 252); // #F8FAFC
    }
}

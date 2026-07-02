package ui.atoms;

import javax.swing.JLabel;
import java.awt.Font;

import config.ThemeBinder;
import config.theme.interfaces.Theme;
import config.theme.interfaces.ThemeObserver;

public class Title extends JLabel implements ThemeObserver {

    public enum Variant {
        H1, H2, H3, H4, H5, H6
    }

    private Variant currentVariant = null;
    private Integer currentStyle = null; // null significa que hereda el estilo del Theme

    private Title(String text) {
        super(text);
        this.setHorizontalAlignment(JLabel.CENTER);
        this.setOpaque(true);
        ThemeBinder.bind(this, this);
    }

    // Factory methods por variante
    public static Title h1(String text) {
        return new Title(text).variant(Variant.H1);
    }

    public static Title h2(String text) {
        return new Title(text).variant(Variant.H2);
    }

    public static Title h3(String text) {
        return new Title(text).variant(Variant.H3);
    }

    public static Title h4(String text) {
        return new Title(text).variant(Variant.H4);
    }

    public static Title h5(String text) {
        return new Title(text).variant(Variant.H5);
    }

    public static Title h6(String text) {
        return new Title(text).variant(Variant.H6);
    }

    // Fluent chaining para tamaño: devuelve this
    public Title variant(Variant variant) {
        this.currentVariant = variant;
        this.applyVariant();
        return this;
    }

    // Fluent chaining para estilos
    public Title bold() {
        this.currentStyle = Font.BOLD;
        this.applyVariant();
        return this;
    }

    public Title italic() {
        this.currentStyle = Font.ITALIC;
        this.applyVariant();
        return this;
    }

    public Title boldItalic() {
        this.currentStyle = Font.BOLD | Font.ITALIC;
        this.applyVariant();
        return this;
    }

    public Title regular() {
        this.currentStyle = Font.PLAIN;
        this.applyVariant();
        return this;
    }

    private void applyVariant() {
        float size = this.getFont().getSize2D();
        
        if (this.currentVariant != null) {
            switch (this.currentVariant) {
                case H1: size = 32f; break;
                case H2: size = 28f; break;
                case H3: size = 24f; break;
                case H4: size = 20f; break;
                case H5: size = 16f; break;
                case H6: size = 12f; break;
            }
        }

        int style = (this.currentStyle != null) ? this.currentStyle : this.getFont().getStyle();
        
        this.setFont(this.getFont().deriveFont(style, size));
    }

    @Override
    public void onThemeChanged(Theme newTheme) {
        // transparent background for the title
        this.setBackground(newTheme.getTitleBackgroundColor());
        this.setForeground(newTheme.getTitleTextColor());
        this.setFont(newTheme.getFont());
        this.applyVariant();
        this.repaint();
    }

}

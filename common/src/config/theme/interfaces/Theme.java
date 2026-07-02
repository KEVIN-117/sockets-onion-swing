package config.theme.interfaces;

import java.awt.Color;
import java.awt.Font;

public interface Theme {
    // Define methods to get theme properties, such as colors, fonts, etc.
    Color getBackgroundColor();

    Color getTextColor();

    Color getButtonBackgroundColor();

    Color getButtonTextColor();

    // Add more methods as needed
    Font getFont();

    Color getLabelBackgroundColor();

    Color getLabelTextColor();

    Color getTitleBackgroundColor();

    Color getTitleTextColor();

    Color getInputBackgroundColor();

    Color getInputTextColor();
}

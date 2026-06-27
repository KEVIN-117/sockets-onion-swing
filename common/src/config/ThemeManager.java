package config;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

import config.theme.LightTheme;
import config.theme.interfaces.Subscription;
import config.theme.interfaces.Theme;
import config.theme.interfaces.ThemeObserver;

public class ThemeManager {
    private static ThemeManager instance;
    private Theme currentTheme;
    private final List<ThemeObserver> observers;

    private ThemeManager() {
        // Default theme
        currentTheme = new LightTheme();
        // Thread-safe list for scalable observer management
        observers = new CopyOnWriteArrayList<>();
    }

    public static ThemeManager getInstance() {
        if (instance == null) {
            instance = new ThemeManager();
        }
        return instance;
    }

    /**
     * Subscribes an observer and returns a Subscription to manage its lifecycle.
     */
    public Subscription subscribe(ThemeObserver observer) {
        observers.add(observer);
        // Apply immediately
        observer.onThemeChanged(currentTheme);
        
        return () -> observers.remove(observer);
    }

    public void setTheme(Theme theme) {
        this.currentTheme = theme;
        // Apply the theme to the application
        notifyObservers();
    }

    public Theme getCurrentTheme() {
        return currentTheme;
    }

    private void notifyObservers() {
        for (ThemeObserver observer : observers) {
            observer.onThemeChanged(currentTheme);
        }
    }

}

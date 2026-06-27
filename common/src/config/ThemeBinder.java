package config;

import java.awt.event.HierarchyEvent;
import java.awt.event.HierarchyListener;

import javax.swing.JComponent;

import config.theme.interfaces.Subscription;
import config.theme.interfaces.ThemeObserver;

public class ThemeBinder {

    /**
     * Binds a JComponent to the ThemeManager.
     * It automatically handles unsubscription when the component is removed from the UI hierarchy,
     * ensuring zero memory leaks and zero boilerplate code.
     * 
     * @param component The Swing component to bind
     * @param observer The observer logic (usually the component itself)
     */
    public static void bind(JComponent component, ThemeObserver observer) {
        Subscription subscription = ThemeManager.getInstance().subscribe(observer);

        component.addHierarchyListener(new HierarchyListener() {
            @Override
            public void hierarchyChanged(HierarchyEvent e) {
                // Check if the component is no longer displayable or removed from parent
                if ((e.getChangeFlags() & HierarchyEvent.DISPLAYABILITY_CHANGED) != 0) {
                    if (!component.isDisplayable()) {
                        subscription.close();
                        component.removeHierarchyListener(this);
                    }
                }
            }
        });
    }
}

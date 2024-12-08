package fr.univ_lyon1.info.m1.microblog.view;

import javafx.scene.Scene;

/** Class to applicate the Dark Theme. */
public final class DarkTheme implements ThemeStrategy {
    private static DarkTheme instance;

    private DarkTheme() { }

    /** Function that returns only one instance of the class. */
    public static DarkTheme getInstance() {
        if (instance == null) {
            instance = new DarkTheme();
        }
        return instance;
    }
    /**
     * Apply the Normal Theme.
     */
    @Override
    public void applyTheme(final Scene scene) {
        scene.getStylesheets().clear();
        scene.getStylesheets().add(getClass().getResource("/viewDark.css").toExternalForm());
    }
    
      @Override
    public String toString() {
        return "Mode Nocturne";
    }
}

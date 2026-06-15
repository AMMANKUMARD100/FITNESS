package com.formdev.flatlaf;

import javax.swing.plaf.basic.BasicLookAndFeel;

/**
 * Minimal stub of FlatDarkLaf to allow compilation when FlatLaf jar is missing.
 * Replace with the official FlatLaf library for real styling.
 */
public class FlatDarkLaf extends BasicLookAndFeel {
    @Override
    public String getName() {
        return "FlatDarkLaf";
    }

    @Override
    public String getID() {
        return "FlatDarkLaf";
    }

    @Override
    public String getDescription() {
        return "Stub FlatDarkLaf look-and-feel (replace with real jar)";
    }

    @Override
    public boolean isNativeLookAndFeel() {
        return false;
    }

    @Override
    public boolean isSupportedLookAndFeel() {
        return true;
    }
}

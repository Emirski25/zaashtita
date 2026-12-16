package com.mycompany.laptopservice;

import javax.swing.SwingUtilities;

public class Laptopservice {
    public static void main(String[] args) {
        DatabaseManager.initializeDatabase();
        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}

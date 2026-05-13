package ru;

import javax.swing.SwingUtilities;

public class AllTasks {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new Main("Задание 5.1", new ru.part5.Adapter1());
                new Main("Задание 5.2", new ru.part5.Adapter2());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        });
    }
}

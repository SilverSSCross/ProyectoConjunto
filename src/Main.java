import UI.TrueLoginPanel;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TrueLoginPanel adivinar = new TrueLoginPanel();
            adivinar.setVisible(true);
        });
    }
}
package toolbox;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Toolbox toolbox = new Toolbox();
            toolbox.setVisible(true);

        });
    }
}
package toolbox;

import javax.swing.*;
import java.awt.*;

public class Tema {

    private static final Color POZADINA =
        new Color(17, 24, 39);

    private static final Color POLJE =
        new Color(55, 65, 81);

    private static final Color TEKST =
        new Color(243, 244, 246);

    private static final Color IVICA =
        new Color(75, 85, 99);

    private static final Color PLAVA =
        new Color(37, 99, 235);

    public static void postaviTemu() {

        Font font = new Font("Segoe UI", Font.PLAIN, 15);

        UIManager.put("Panel.background", POZADINA);

        UIManager.put("Label.foreground", TEKST);
        UIManager.put("Label.font", font);

        UIManager.put("TextField.background", POLJE);
        UIManager.put("TextField.foreground", TEKST);
        UIManager.put("TextField.caretForeground", TEKST);
        UIManager.put("TextField.selectionBackground", PLAVA);
        UIManager.put("TextField.selectionForeground", TEKST);
        UIManager.put("TextField.inactiveForeground", TEKST);

        UIManager.put("TextField.font", font);

        UIManager.put(
            "TextField.border",
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(IVICA),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
            )
        );

        UIManager.put("FormattedTextField.background", POLJE);
        UIManager.put("FormattedTextField.foreground", TEKST);
        UIManager.put("FormattedTextField.caretForeground", TEKST);
        UIManager.put("FormattedTextField.font", font);

        UIManager.put("ComboBox.background", POLJE);
        UIManager.put("ComboBox.foreground", TEKST);
        UIManager.put("ComboBox.selectionBackground", PLAVA);
        UIManager.put("ComboBox.selectionForeground", TEKST);
        UIManager.put("ComboBox.font", font);

        UIManager.put("Spinner.background", POLJE);
        UIManager.put("Spinner.foreground", TEKST);
        UIManager.put("Spinner.font", font);

        UIManager.put("Button.background", PLAVA);
        UIManager.put("Button.foreground", TEKST);
        UIManager.put("Button.select", new Color(29, 78, 216));
        UIManager.put("Button.font", font);

        UIManager.put("CheckBox.background", POZADINA);
        UIManager.put("CheckBox.foreground", TEKST);
        UIManager.put("CheckBox.font", font);

        UIManager.put("List.background", POLJE);
        UIManager.put("List.foreground", TEKST);
        UIManager.put("List.selectionBackground", PLAVA);
        UIManager.put("List.selectionForeground", TEKST);

        UIManager.put("OptionPane.background", POZADINA);
        UIManager.put("OptionPane.messageForeground", TEKST);
    }
}

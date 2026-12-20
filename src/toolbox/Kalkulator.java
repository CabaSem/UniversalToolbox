package toolbox;

import javax.swing.*;
import java.awt.*;

public class Kalkulator extends Alat {

    public Kalkulator() {
        super("Kalkulator");
    }

    public double izracunaj(
        double prvi, double drugi, String operacija
    ) {

        if (!Double.isFinite(prvi)
                || !Double.isFinite(drugi)) {
            throw new IllegalArgumentException(
                "Unesite ispravne brojeve!"
            );
        }

        switch (operacija) {

            case "+":
                return prvi + drugi;

            case "-":
                return prvi - drugi;

            case "*":
                return prvi * drugi;

            case "/":

                if (drugi == 0) {
                    throw new IllegalArgumentException(
                        "Deljenje nulom nije dozvoljeno!"
                    );
                }

                return prvi / drugi;

            default:
                throw new IllegalArgumentException(
                    "Nepoznata operacija!"
                );
        }
    }

    @Override
    public JPanel kreirajPanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(17, 24, 39));

        JPanel kartica = new JPanel(new GridLayout(0, 1, 0, 10));

        kartica.setBackground(new Color(31, 41, 55));
        kartica.setPreferredSize(new Dimension(400, 440));

        kartica.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel prviLabel = new JLabel("Prvi broj:");
        prviLabel.setForeground(Color.WHITE);

        JTextField prviBroj = new JTextField();

        JLabel operacijaLabel = new JLabel("Operacija:");
        operacijaLabel.setForeground(Color.WHITE);

        JComboBox<String> operacija = new JComboBox<>(
            new String[]{"+", "-", "*", "/"}
        );

        JLabel drugiLabel = new JLabel("Drugi broj:");
        drugiLabel.setForeground(Color.WHITE);

        JTextField drugiBroj = new JTextField();

        JButton izracunajDugme = new JButton("Izračunaj");
        izracunajDugme.setBackground(new Color(37, 99, 235));
        izracunajDugme.setForeground(Color.WHITE);
        izracunajDugme.setFocusPainted(false);

        JLabel rezultat = new JLabel("Rezultat: ");
        rezultat.setForeground(Color.WHITE);
        rezultat.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        izracunajDugme.addActionListener(_ -> {

            try {

                double a = Double.parseDouble(
                    prviBroj.getText().replace(',', '.')
                );

                double b = Double.parseDouble(
                    drugiBroj.getText().replace(',', '.')
                );

                String op = (String) operacija.getSelectedItem();

                double vrednost = izracunaj(a, b, op);

                rezultat.setText("Rezultat: " + vrednost);

            } catch (NumberFormatException ex) {

                rezultat.setText("Unesite ispravne brojeve!");

            } catch (IllegalArgumentException ex) {

                rezultat.setText(ex.getMessage());
            }
        });

        kartica.add(prviLabel);
        kartica.add(prviBroj);
        kartica.add(operacijaLabel);
        kartica.add(operacija);
        kartica.add(drugiLabel);
        kartica.add(drugiBroj);
        kartica.add(izracunajDugme);
        kartica.add(rezultat);

        panel.add(kartica);

        return panel;
    }
}

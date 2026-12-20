package toolbox;

import javax.swing.*;
import java.awt.*;

public class KonvertorTemperature extends Alat {

    public KonvertorTemperature() {
        super("Konvertor temperature");
    }

    public double konvertuj(
        double vrednost, String iz, String u
    ) {

        if (!Double.isFinite(vrednost)) {
            throw new IllegalArgumentException(
                "Neispravna temperatura!"
            );
        }

        double celsius;

        switch (iz) {

            case "Celsius":

                if (vrednost < -273.15) {
                    throw new IllegalArgumentException(
                        "Temperatura je ispod apsolutne nule!"
                    );
                }

                celsius = vrednost;
                break;

            case "Fahrenheit":

                if (vrednost < -459.67) {
                    throw new IllegalArgumentException(
                        "Temperatura je ispod apsolutne nule!"
                    );
                }

                celsius = (vrednost - 32) * 5 / 9;
                break;

            case "Kelvin":

                if (vrednost < 0) {
                    throw new IllegalArgumentException(
                        "Kelvin ne moze biti negativan!"
                    );
                }

                celsius = vrednost - 273.15;
                break;

            default:
                throw new IllegalArgumentException(
                    "Nepoznata jedinica!"
                );
        }

        switch (u) {

            case "Celsius":
                return celsius;

            case "Fahrenheit":
                return celsius * 9 / 5 + 32;

            case "Kelvin":
                return Math.max(0, celsius + 273.15);

            default:
                throw new IllegalArgumentException(
                    "Nepoznata jedinica!"
                );
        }
    }

    @Override
    public JPanel kreirajPanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(17, 24, 39));

        JPanel kartica = new JPanel(
            new GridLayout(0, 1, 0, 10)
        );

        kartica.setPreferredSize(new Dimension(400, 440));
        kartica.setBackground(new Color(31, 41, 55));

        kartica.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel temperaturaLabel = new JLabel("Temperatura:");
        temperaturaLabel.setForeground(Color.WHITE);

        JTextField unos = new JTextField();

        String[] jedinice = {
            "Celsius", "Fahrenheit", "Kelvin"
        };

        JLabel izLabel = new JLabel("Iz jedinice:");
        izLabel.setForeground(Color.WHITE);

        JComboBox<String> izJedinice =
            new JComboBox<>(jedinice);

        JLabel uLabel = new JLabel("U jedinicu:");
        uLabel.setForeground(Color.WHITE);

        JComboBox<String> uJedinicu =
            new JComboBox<>(jedinice);

        uJedinicu.setSelectedItem("Fahrenheit");

        JButton konvertujDugme = new JButton("Konvertuj");
        konvertujDugme.setBackground(new Color(37, 99, 235));
        konvertujDugme.setForeground(Color.WHITE);
        konvertujDugme.setFocusPainted(false);

        JLabel rezultat = new JLabel("Rezultat:");
        rezultat.setForeground(Color.WHITE);
        rezultat.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        konvertujDugme.addActionListener(e -> {

            try {

                double temperatura = Double.parseDouble(
                    unos.getText().replace(',', '.')
                );

                String iz = (String) izJedinice.getSelectedItem();
                String u = (String) uJedinicu.getSelectedItem();

                double vrednost = konvertuj(
                    temperatura, iz, u
                );

                rezultat.setText(
                    String.format("Rezultat: %.2f", vrednost)
                    + " " + u
                );

            } catch (NumberFormatException ex) {

                rezultat.setText("Neispravan unos!");

            } catch (IllegalArgumentException ex) {

                rezultat.setText(
                    "Neispravna temperatura!"
                );
            }
        });

        kartica.add(temperaturaLabel);
        kartica.add(unos);
        kartica.add(izLabel);
        kartica.add(izJedinice);
        kartica.add(uLabel);
        kartica.add(uJedinicu);
        kartica.add(konvertujDugme);
        kartica.add(rezultat);

        panel.add(kartica);

        return panel;
    }
}

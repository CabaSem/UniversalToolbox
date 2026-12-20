package toolbox;

import javax.swing.*;
import java.awt.*;

public class KonvertorJedinica extends Alat {

    public KonvertorJedinica() {
        super("Konvertor jedinica");
    }

    private double faktor(String jedinica) {

        switch (jedinica) {

            case "mm":
                return 0.001;

            case "cm":
                return 0.01;

            case "m":
                return 1;

            case "km":
                return 1000;

            default:
                throw new IllegalArgumentException(
                    "Nepoznata jedinica!"
                );
        }
    }

    public double konvertuj(
        double vrednost, String iz, String u
    ) {

        if (!Double.isFinite(vrednost) || vrednost < 0) {

            throw new IllegalArgumentException(
                "Unesite ispravnu vrednost!"
            );
        }

        double metri = vrednost * faktor(iz);

        return metri / faktor(u);
    }

    @Override
    public JPanel kreirajPanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(17, 24, 39));

        JPanel kartica = new JPanel(
            new GridLayout(0, 1, 0, 10)
        );

        kartica.setBackground(new Color(31, 41, 55));
        kartica.setPreferredSize(new Dimension(400, 440));

        kartica.setBorder(
            BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel vrednostLabel = new JLabel("Vrednost:");
        vrednostLabel.setForeground(Color.WHITE);

        JTextField unos = new JTextField();

        String[] jedinice = {"mm", "cm", "m", "km"};

        JLabel izLabel = new JLabel("Iz jedinice:");
        izLabel.setForeground(Color.WHITE);

        JComboBox<String> izJedinice =
            new JComboBox<>(jedinice);

        JLabel uLabel = new JLabel("U jedinicu:");
        uLabel.setForeground(Color.WHITE);

        JComboBox<String> uJedinicu =
            new JComboBox<>(jedinice);

        uJedinicu.setSelectedItem("m");

        JButton konvertujDugme = new JButton("Konvertuj");
        konvertujDugme.setBackground(new Color(37, 99, 235));
        konvertujDugme.setForeground(Color.WHITE);
        konvertujDugme.setFocusPainted(false);

        JLabel rezultat = new JLabel("Rezultat:");
        rezultat.setForeground(Color.WHITE);
        rezultat.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        konvertujDugme.addActionListener(_ -> {

            try {

                double broj = Double.parseDouble(
                    unos.getText().replace(',', '.')
                );

                String iz = (String) izJedinice.getSelectedItem();
                String u = (String) uJedinicu.getSelectedItem();

                double vrednost = konvertuj(broj, iz, u);

                rezultat.setText(
                    "Rezultat: " + vrednost + " " + u
                );

            } catch (NumberFormatException ex) {

                rezultat.setText("Neispravan unos!");

            } catch (IllegalArgumentException ex) {

                rezultat.setText(ex.getMessage());
            }
        });

        kartica.add(vrednostLabel);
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
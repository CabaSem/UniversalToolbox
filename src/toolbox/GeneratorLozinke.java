package toolbox;

import javax.swing.*;
import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;

public class GeneratorLozinke extends Alat {

    private final String malaSlova =
        "abcdefghijklmnopqrstuvwxyz";

    private final String velikaSlova =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private final String brojevi =
        "0123456789";

    private final String simboli =
        "!@#$%^&*()-_=+?";

    private final SecureRandom random = new SecureRandom();

    public GeneratorLozinke() {
        super("Generator lozinke");
    }

    public String generisi(
        int duzina,
        boolean mala,
        boolean velika,
        boolean broj,
        boolean simbol
    ) {

        if (duzina < 8 || duzina > 64) {

            throw new IllegalArgumentException(
                "Duzina mora biti od 8 do 64!"
            );
        }

        ArrayList<String> grupe = new ArrayList<>();

        if (mala) {
            grupe.add(malaSlova);
        }

        if (velika) {
            grupe.add(velikaSlova);
        }

        if (broj) {
            grupe.add(brojevi);
        }

        if (simbol) {
            grupe.add(simboli);
        }

        if (grupe.isEmpty()) {

            throw new IllegalArgumentException(
                "Izaberite bar jednu opciju!"
            );
        }

        StringBuilder karakteri = new StringBuilder();

        ArrayList<Character> lozinka = new ArrayList<>();

        for (String grupa : grupe) {

            karakteri.append(grupa);

            int indeks = random.nextInt(grupa.length());

            lozinka.add(grupa.charAt(indeks));
        }

        while (lozinka.size() < duzina) {

            int indeks = random.nextInt(
                karakteri.length()
            );

            lozinka.add(karakteri.charAt(indeks));
        }

        Collections.shuffle(lozinka, random);

        StringBuilder rezultat = new StringBuilder();

        for (char znak : lozinka) {
            rezultat.append(znak);
        }

        return rezultat.toString();
    }

    @Override
    public JPanel kreirajPanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(17, 24, 39));

        JPanel kartica = new JPanel(
            new GridLayout(0, 1, 0, 10)
        );

        kartica.setPreferredSize(new Dimension(450, 460));
        kartica.setBackground(new Color(31, 41, 55));

        kartica.setBorder(
            BorderFactory.createEmptyBorder(
                25, 25, 25, 25
            )
        );

        JLabel duzinaLabel = new JLabel("Duzina lozinke:");
        duzinaLabel.setForeground(Color.WHITE);

        JSpinner duzina = new JSpinner(
            new SpinnerNumberModel(16, 8, 64, 1)
        );

        JCheckBox mala = new JCheckBox(
            "Mala slova (a-z)", true
        );

        JCheckBox velika = new JCheckBox(
            "Velika slova (A-Z)", true
        );

        JCheckBox broj = new JCheckBox(
            "Brojevi (0-9)", true
        );

        JCheckBox simbol = new JCheckBox(
            "Specijalni karakteri (!@#$)", true
        );

        JCheckBox[] opcije = {
            mala, velika, broj, simbol
        };

        for (JCheckBox opcija : opcije) {
            opcija.setOpaque(false);
            opcija.setForeground(Color.WHITE);
            opcija.setFocusPainted(false);
        }

        JButton generisiDugme = new JButton("Generisi");
        generisiDugme.setBackground(new Color(37, 99, 235));
        generisiDugme.setForeground(Color.WHITE);
        generisiDugme.setFocusPainted(false);

        JTextField rezultat = new JTextField();
        rezultat.setEditable(false);
        rezultat.setFont(
            new Font("Consolas", Font.PLAIN, 16)
        );

        JButton kopiraj = new JButton("Kopiraj lozinku");
        kopiraj.setBackground(new Color(55, 65, 81));
        kopiraj.setForeground(Color.WHITE);

        JLabel status = new JLabel(" ");
        status.setForeground(Color.WHITE);

        generisiDugme.addActionListener(_ -> {

            try {

                duzina.commitEdit();

                int brojKaraktera = (int) duzina.getValue();

                String lozinka = generisi(
                    brojKaraktera,
                    mala.isSelected(),
                    velika.isSelected(),
                    broj.isSelected(),
                    simbol.isSelected()
                );

                rezultat.setText(lozinka);

                status.setForeground(Color.GREEN);
                status.setText("Lozinka je generisana!");

            } catch (IllegalArgumentException ex) {

                rezultat.setText("");
                status.setForeground(Color.RED);
                status.setText(ex.getMessage());

            } catch (java.text.ParseException ex) {

                rezultat.setText("");
                status.setForeground(Color.RED);
                status.setText("Neispravna duzina!");
            }
        });

        kopiraj.addActionListener(_ -> {

            if (!rezultat.getText().isEmpty()) {

                try {

                    StringSelection tekst =
                        new StringSelection(rezultat.getText());

                    Toolkit.getDefaultToolkit()
                        .getSystemClipboard()
                        .setContents(tekst, null);

                    status.setForeground(Color.GREEN);
                    status.setText("Lozinka je kopirana!");

                } catch (IllegalStateException ex) {

                    status.setForeground(Color.RED);
                    status.setText("Kopiranje nije uspelo!");
                }

            } else {

                status.setForeground(Color.RED);
                status.setText("Prvo generisite lozinku!");
            }
        });

        kartica.add(duzinaLabel);
        kartica.add(duzina);
        kartica.add(mala);
        kartica.add(velika);
        kartica.add(broj);
        kartica.add(simbol);
        kartica.add(generisiDugme);
        kartica.add(rezultat);
        kartica.add(kopiraj);
        kartica.add(status);

        panel.add(kartica);

        return panel;
    }
}

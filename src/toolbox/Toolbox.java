package toolbox;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Toolbox extends JFrame {

    private ArrayList<Alat> alati = new ArrayList<>();

    private JPanel bocniMeni;
    private JPanel glavniPanel;
    private JLabel naslov;
    private JButton aktivnoDugme;

    private final Color pozadina = new Color(17, 24, 39);
    private final Color meniBoja = new Color(31, 41, 55);
    private final Color plava = new Color(37, 99, 235);

    public Toolbox() {

        setTitle("Universal Toolbox");
        setSize(1050, 650);
        setMinimumSize(new Dimension(800, 500));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(pozadina);

        alati.add(new Kalkulator());
        alati.add(new KonvertorJedinica());
        alati.add(new KonvertorTemperature());
        alati.add(new GeneratorLozinke());
        alati.add(new AutoClicker());
        alati.add(new ColorPicker());

        kreirajMeni();
        kreirajGlavniPanel();

        if (!alati.isEmpty()) {
            JButton prvoDugme =
                (JButton) bocniMeni.getComponent(2);

            prikaziAlat(alati.get(0), prvoDugme);
        }
    }

    private void kreirajMeni() {

        bocniMeni = new JPanel();
        bocniMeni.setBackground(meniBoja);
        bocniMeni.setPreferredSize(new Dimension(240, 0));
        bocniMeni.setLayout(
            new BoxLayout(bocniMeni, BoxLayout.Y_AXIS)
        );

        bocniMeni.setBorder(
            BorderFactory.createEmptyBorder(20, 12, 20, 12)
        );

        JLabel logo = new JLabel("UNIVERSAL TOOLBOX");
        logo.setFont(new Font("Segoe UI", Font.BOLD, 17));
        logo.setForeground(Color.WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        bocniMeni.add(logo);
        bocniMeni.add(Box.createVerticalStrut(30));

        for (Alat alat : alati) {

            JButton dugme = new JButton(alat.getNaziv());

            dugme.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 45)
            );

            dugme.setBackground(meniBoja);
            dugme.setForeground(Color.WHITE);
            dugme.setFont(
                new Font("Segoe UI", Font.PLAIN, 15)
            );

            dugme.setFocusPainted(false);
            dugme.setBorderPainted(false);
            dugme.setHorizontalAlignment(SwingConstants.LEFT);
            dugme.setAlignmentX(Component.CENTER_ALIGNMENT);
            dugme.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
            );

            dugme.addActionListener(e -> {
                prikaziAlat(alat, dugme);
            });

            bocniMeni.add(dugme);
            bocniMeni.add(Box.createVerticalStrut(8));
        }

        add(bocniMeni, BorderLayout.WEST);
    }

    private void kreirajGlavniPanel() {

        JPanel sadrzaj = new JPanel(new BorderLayout(0, 20));
        sadrzaj.setBackground(pozadina);

        sadrzaj.setBorder(
            BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        naslov = new JLabel("Universal Toolbox");
        naslov.setForeground(Color.WHITE);
        naslov.setFont(
            new Font("Segoe UI", Font.BOLD, 28)
        );

        glavniPanel = new JPanel(new BorderLayout());
        glavniPanel.setBackground(pozadina);

        sadrzaj.add(naslov, BorderLayout.NORTH);
        sadrzaj.add(glavniPanel, BorderLayout.CENTER);

        add(sadrzaj, BorderLayout.CENTER);
    }

    private void prikaziAlat(Alat alat, JButton dugme) {

        if (aktivnoDugme != null) {
            aktivnoDugme.setBackground(meniBoja);
        }

        aktivnoDugme = dugme;
        aktivnoDugme.setBackground(plava);

        naslov.setText(alat.getNaziv());

        glavniPanel.removeAll();

        glavniPanel.add(
            alat.kreirajPanel(), BorderLayout.CENTER
        );

        glavniPanel.revalidate();
        glavniPanel.repaint();
    }
}

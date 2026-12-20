package toolbox;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Toolbox extends JFrame {
	
	private static final long serialVersionUID = 1L;

    private final ArrayList<Alat> alati = new ArrayList<>();

    private JPanel bocniMeni;
    private JPanel glavniPanel;

    private JLabel naslov;

    private JButton aktivnoDugme;
    private JButton prvoDugme;

    private final Color pozadina =
        new Color(17, 24, 39);

    private final Color meniBoja =
        new Color(31, 41, 55);

    private final Color plava =
        new Color(37, 99, 235);

    private final Color hoverBoja =
        new Color(55, 65, 81);

    public Toolbox() {

        setTitle("Universal Toolbox");
        setSize(1100, 700);
        setMinimumSize(new Dimension(900, 650));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(pozadina);

        ucitajAlate();

        kreirajMeni();
        kreirajGlavniPanel();

        if (!alati.isEmpty()) {
            prikaziAlat(alati.get(0), prvoDugme);
        }
    }

    private void ucitajAlate() {

        alati.add(new Kalkulator());
        alati.add(new KonvertorJedinica());
        alati.add(new KonvertorTemperature());
        alati.add(new GeneratorLozinke());
        alati.add(new AutoClicker());
        alati.add(new ColorPicker());
    }

    private void kreirajMeni() {

        bocniMeni = new JPanel(new BorderLayout());

        bocniMeni.setBackground(meniBoja);
        bocniMeni.setPreferredSize(new Dimension(250, 0));

        bocniMeni.setBorder(
            BorderFactory.createEmptyBorder(
                25, 15, 20, 15
            )
        );

        JLabel logo = new JLabel(
            "UNIVERSAL TOOLBOX",
            SwingConstants.CENTER
        );

        logo.setFont(
            new Font("Segoe UI", Font.BOLD, 18)
        );

        logo.setForeground(Color.WHITE);

        logo.setBorder(
            BorderFactory.createEmptyBorder(
                0, 0, 30, 0
            )
        );

        JPanel dugmadPanel = new JPanel(
            new GridLayout(0, 1, 0, 8)
        );

        dugmadPanel.setOpaque(false);

        String[] simboli = {
        	    "±", "↔", "°", "*", "+", "■"
        	};

        for (int i = 0; i < alati.size(); i++) {

            Alat alat = alati.get(i);

            String simbol = i < simboli.length
                ? simboli[i] : "•";

            JButton dugme = kreirajDugme(
                alat, simbol
            );

            if (prvoDugme == null) {
                prvoDugme = dugme;
            }

            dugmadPanel.add(dugme);
        }

        JPanel gornjiPanel = new JPanel(
            new BorderLayout()
        );

        gornjiPanel.setOpaque(false);

        gornjiPanel.add(logo, BorderLayout.NORTH);
        gornjiPanel.add(dugmadPanel, BorderLayout.CENTER);

        JLabel verzija = new JLabel(
            "Universal Toolbox v1.0",
            SwingConstants.CENTER
        );

        verzija.setForeground(
            new Color(156, 163, 175)
        );

        verzija.setFont(
            new Font("Segoe UI", Font.PLAIN, 12)
        );

        bocniMeni.add(gornjiPanel, BorderLayout.NORTH);
        bocniMeni.add(verzija, BorderLayout.SOUTH);

        add(bocniMeni, BorderLayout.WEST);
    }

    private JButton kreirajDugme(
        Alat alat, String simbol
    ) {

        JButton dugme = new JButton(
            simbol + "    " + alat.getNaziv()
        );

        dugme.setPreferredSize(new Dimension(220, 48));
        dugme.setBackground(meniBoja);
        dugme.setForeground(Color.WHITE);

        dugme.setFont(
            new Font("Segoe UI", Font.PLAIN, 15)
        );

        dugme.setHorizontalAlignment(
            SwingConstants.LEFT
        );

        dugme.setBorder(
            BorderFactory.createEmptyBorder(
                10, 15, 10, 10
            )
        );

        dugme.setFocusPainted(false);
        dugme.setOpaque(true);

        dugme.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        dugme.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                if (dugme != aktivnoDugme) {
                    dugme.setBackground(hoverBoja);
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {

                if (dugme != aktivnoDugme) {
                    dugme.setBackground(meniBoja);
                }
            }
        });

        dugme.addActionListener(_ -> {

            prikaziAlat(alat, dugme);

        });

        return dugme;
    }

    private void kreirajGlavniPanel() {

        JPanel sadrzaj = new JPanel(
            new BorderLayout(0, 20)
        );

        sadrzaj.setBackground(pozadina);

        sadrzaj.setBorder(
            BorderFactory.createEmptyBorder(
                30, 35, 25, 35
            )
        );

        naslov = new JLabel("Universal Toolbox");

        naslov.setForeground(Color.WHITE);

        naslov.setFont(
            new Font("Segoe UI", Font.BOLD, 30)
        );

        glavniPanel = new JPanel(new BorderLayout());
        glavniPanel.setBackground(pozadina);

        sadrzaj.add(naslov, BorderLayout.NORTH);
        sadrzaj.add(glavniPanel, BorderLayout.CENTER);

        add(sadrzaj, BorderLayout.CENTER);
    }

    private void prikaziAlat(
        Alat alat, JButton dugme
    ) {

        if (aktivnoDugme == dugme) {
            return;
        }

        if (aktivnoDugme != null) {
            aktivnoDugme.setBackground(meniBoja);
        }

        aktivnoDugme = dugme;
        aktivnoDugme.setBackground(plava);

        naslov.setText(alat.getNaziv());

        glavniPanel.removeAll();

        glavniPanel.add(
            alat.kreirajPanel(),
            BorderLayout.CENTER
        );

        glavniPanel.revalidate();
        glavniPanel.repaint();
    }
}
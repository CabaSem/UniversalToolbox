package toolbox;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AutoClicker extends Alat {

    private Timer timer;
    private Timer stoperica;

    private int izvrsenoKlikova;
    private int testKlikovi;
    private long pocetak;

    private JButton kontrola;
    private JButton testDugme;

    private JLabel status;
    private JLabel brojacLabel;
    private JLabel vremeLabel;

    private JDialog testProzor;

    private final Color pozadina = new Color(17, 24, 39);
    private final Color karticaBoja = new Color(31, 41, 55);
    private final Color plava = new Color(37, 99, 235);

    public AutoClicker() {
        super("Auto Clicker");
    }

    private void zaustavi(String poruka) {

        if (timer != null) {
            timer.stop();
            timer = null;
        }

        if (stoperica != null) {
            stoperica.stop();
            osveziVreme();
            stoperica = null;
        }

        kontrola.setText("Pokreni (F6)");
        kontrola.setBackground(new Color(22, 163, 74));

        status.setText(
            poruka + " | Klikovi: " + izvrsenoKlikova
        );
    }

    private void osveziVreme() {

        if (vremeLabel != null) {

            double sekunde =
                (System.nanoTime() - pocetak)
                / 1_000_000_000.0;

            vremeLabel.setText(
                String.format("%.1f s", sekunde)
            );
        }
    }

    private boolean naTestDugmetu(Point pozicija) {

        if (testDugme == null || !testDugme.isShowing()) {
            return false;
        }

        Point lokacija = testDugme.getLocationOnScreen();

        Rectangle granice = new Rectangle(
            lokacija, testDugme.getSize()
        );

        return granice.contains(pozicija);
    }

    private void pokreni(
        int interval,
        int maksimum,
        int taster,
        JPanel panel
    ) {

        if (interval < 20 || interval > 10000
                || maksimum < 1 || maksimum > 10000) {

            status.setText("Neispravne vrednosti!");
            return;
        }

        try {

            Robot robot = new Robot();

            izvrsenoKlikova = 0;
            testKlikovi = 0;

            if (brojacLabel != null) {
                brojacLabel.setText("0");
            }

            pocetak = System.nanoTime();

            kontrola.setText("Zaustavi (F6)");
            kontrola.setBackground(new Color(220, 38, 38));

            status.setText("Pocetak za 2 sekunde...");

            stoperica = new Timer(100, _ -> {
                osveziVreme();
            });

            stoperica.start();

            timer = new Timer(interval, _ -> {

                PointerInfo pokazivac =
                    MouseInfo.getPointerInfo();

                Window glavniProzor =
                    SwingUtilities.getWindowAncestor(panel);

                if (pokazivac == null
                        || glavniProzor == null) {

                    zaustavi("Zaustavljen");
                    return;
                }

                Point pozicija = pokazivac.getLocation();

                // Spregavanje klikova u glavnom prozoru,
                // osim na dugmetu za testiranje.

                if (glavniProzor.getBounds().contains(pozicija)
                        && !naTestDugmetu(pozicija)) {

                    status.setText("Pomerite mis izvan menija!");
                    return;
                }

                try {

                    robot.mousePress(taster);
                    robot.mouseRelease(taster);

                    izvrsenoKlikova++;

                    status.setText(
                        "Klikovi: " + izvrsenoKlikova
                        + " / " + maksimum
                    );

                    if (izvrsenoKlikova >= maksimum) {
                        zaustavi("Zavrseno");
                    }

                } catch (RuntimeException ex) {

                    zaustavi("Greska pri kliku!");

                }
            });

            timer.setInitialDelay(2000);
            timer.start();

        } catch (AWTException | SecurityException ex) {

            zaustavi("Robot nije dostupan!");

        }
    }

    private void podesiPrecice(JComponent komponenta) {

        komponenta.getInputMap(
            JComponent.WHEN_IN_FOCUSED_WINDOW
        ).put(
            KeyStroke.getKeyStroke("F6"),
            "toggle"
        );

        komponenta.getActionMap().put(
            "toggle",
            new AbstractAction() {

                @Override
                public void actionPerformed(ActionEvent e) {

                    kontrola.doClick();

                }
            }
        );

        komponenta.getInputMap(
            JComponent.WHEN_IN_FOCUSED_WINDOW
        ).put(
            KeyStroke.getKeyStroke("ESCAPE"),
            "stop"
        );

        komponenta.getActionMap().put(
            "stop",
            new AbstractAction() {

                @Override
                public void actionPerformed(ActionEvent e) {

                    zaustavi("Zaustavljen");

                }
            }
        );
    }

    private void otvoriTestProzor(JPanel panel) {

        if (testProzor != null
                && testProzor.isDisplayable()) {

            testProzor.toFront();
            return;
        }

        Window vlasnik =
            SwingUtilities.getWindowAncestor(panel);

        testProzor = new JDialog(vlasnik);

        testProzor.setTitle("Click Test");
        testProzor.setSize(320, 360);
        testProzor.setAlwaysOnTop(true);
        testProzor.setLocationRelativeTo(vlasnik);

        testProzor.setDefaultCloseOperation(
            JDialog.DISPOSE_ON_CLOSE
        );

        JPanel sadrzaj = new JPanel(
            new GridLayout(0, 1, 0, 10)
        );

        sadrzaj.setBackground(pozadina);

        sadrzaj.setBorder(
            BorderFactory.createEmptyBorder(
                15, 15, 15, 15
            )
        );

        testDugme = new JButton("Klikni ovde!");

        testDugme.setBackground(plava);
        testDugme.setForeground(Color.WHITE);

        testDugme.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        JLabel klikovi = new JLabel(
            "Broj klikova",
            SwingConstants.CENTER
        );

        klikovi.setForeground(Color.WHITE);

        brojacLabel = new JLabel(
            String.valueOf(testKlikovi),
            SwingConstants.CENTER
        );

        brojacLabel.setForeground(
            new Color(96, 165, 250)
        );

        brojacLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 32)
        );

        JLabel vreme = new JLabel(
            "Vreme",
            SwingConstants.CENTER
        );

        vreme.setForeground(Color.WHITE);

        vremeLabel = new JLabel(
            "0.0 s",
            SwingConstants.CENTER
        );

        vremeLabel.setForeground(Color.GREEN);

        vremeLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 24)
        );

        JButton resetuj = new JButton("Resetuj");

        testDugme.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                testKlikovi++;

                brojacLabel.setText(
                    String.valueOf(testKlikovi)
                );
            }
        });

        resetuj.addActionListener(_ -> {

            if (timer != null && timer.isRunning()) {

                zaustavi("Zaustavljen");
            }

            testKlikovi = 0;
            izvrsenoKlikova = 0;

            brojacLabel.setText("0");
            vremeLabel.setText("0.0 s");

            status.setText("Status: Spreman");
        });

        testProzor.addWindowListener(new WindowAdapter() {

            @Override
            public void windowClosing(WindowEvent e) {

                zaustavi("Zaustavljen");

            }
        });

        sadrzaj.add(testDugme);
        sadrzaj.add(klikovi);
        sadrzaj.add(brojacLabel);
        sadrzaj.add(vreme);
        sadrzaj.add(vremeLabel);
        sadrzaj.add(resetuj);

        if (timer != null && timer.isRunning()) {
            osveziVreme();
        }

        testProzor.add(sadrzaj);

        podesiPrecice(sadrzaj);

        testProzor.setVisible(true);
    }

    private JLabel kreirajLabel(String tekst) {

        JLabel label = new JLabel(tekst);
        label.setForeground(Color.WHITE);

        return label;
    }

    @Override
    public JPanel kreirajPanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(pozadina);

        JPanel kartica = new JPanel(
            new GridLayout(0, 1, 0, 10)
        );

        kartica.setPreferredSize(new Dimension(450, 460));
        kartica.setBackground(karticaBoja);

        kartica.setBorder(
            BorderFactory.createEmptyBorder(
                25, 25, 25, 25
            )
        );

        JSpinner interval = new JSpinner(
            new SpinnerNumberModel(100, 20, 10000, 10)
        );

        JSpinner brojKlikova = new JSpinner(
            new SpinnerNumberModel(100, 1, 10000, 1)
        );

        JComboBox<String> taster = new JComboBox<>(
            new String[]{"Levi taster", "Desni taster"}
        );

        kontrola = new JButton("Pokreni (F6)");

        kontrola.setBackground(new Color(22, 163, 74));
        kontrola.setForeground(Color.WHITE);

        JButton test = new JButton("Otvori test prozor");

        test.setBackground(plava);
        test.setForeground(Color.WHITE);

        status = kreirajLabel("Status: Spreman");

        kontrola.addActionListener(_ -> {

            if (timer != null && timer.isRunning()) {

                zaustavi("Zaustavljen");
                return;
            }

            try {

                interval.commitEdit();
                brojKlikova.commitEdit();

                int dugmeMisa =
                    taster.getSelectedIndex() == 0
                    ? InputEvent.BUTTON1_DOWN_MASK
                    : InputEvent.BUTTON3_DOWN_MASK;

                pokreni(
                    (int) interval.getValue(),
                    (int) brojKlikova.getValue(),
                    dugmeMisa,
                    panel
                );

            } catch (java.text.ParseException ex) {

                status.setText("Neispravan unos!");

            }
        });

        test.addActionListener(_ -> {

            otvoriTestProzor(panel);

        });

        panel.addHierarchyListener(e -> {

            if ((e.getChangeFlags()
                    & HierarchyEvent.SHOWING_CHANGED) != 0
                    && !panel.isShowing()) {

                zaustavi("Zaustavljen");

                if (testProzor != null) {
                    testProzor.dispose();
                    testProzor = null;
                }
            }
        });

        kartica.add(kreirajLabel("Interval klika (ms):"));
        kartica.add(interval);
        kartica.add(kreirajLabel("Broj klikova:"));
        kartica.add(brojKlikova);
        kartica.add(kreirajLabel("Taster misa:"));
        kartica.add(taster);
        kartica.add(kontrola);
        kartica.add(test);
        kartica.add(status);

        panel.add(kartica);

        podesiPrecice(panel);

        return panel;
    }
}
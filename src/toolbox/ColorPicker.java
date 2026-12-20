package toolbox;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.datatransfer.StringSelection;

public class ColorPicker extends Alat {

    private Timer timer;
    private Robot robot;
    private GraphicsDevice ekran;

    private Color izabranaBoja;

    private JPanel prikazBoje;
    private JLabel hexLabel;
    private JLabel rgbLabel;
    private JLabel status;

    private JButton kontrola;

    private final Color pozadina =
        new Color(17, 24, 39);

    private final Color karticaBoja =
        new Color(31, 41, 55);

    public ColorPicker() {
        super("Color Picker");
    }

    public String getHex(Color boja) {

        return String.format(
            "#%02X%02X%02X",
            boja.getRed(),
            boja.getGreen(),
            boja.getBlue()
        );
    }

    public String getRGB(Color boja) {

        return boja.getRed() + ", "
            + boja.getGreen() + ", "
            + boja.getBlue();
    }

    private void ocitajBoju(JPanel panel) {

        try {

            PointerInfo pokazivac =
                MouseInfo.getPointerInfo();

            if (pokazivac == null) {
                return;
            }

            Point pozicija = pokazivac.getLocation();

            Window prozor =
                SwingUtilities.getWindowAncestor(panel);

            // Ne ocitavamo boju unutar nase aplikacije.

            if (prozor != null
                    && prozor.getBounds().contains(pozicija)) {

                return;
            }

            if (robot == null
                    || ekran != pokazivac.getDevice()) {

                ekran = pokazivac.getDevice();

                robot = new Robot(ekran);
            }

            izabranaBoja = robot.getPixelColor(
                pozicija.x,
                pozicija.y
            );

            prikazBoje.setBackground(izabranaBoja);

            hexLabel.setText(
                "HEX: " + getHex(izabranaBoja)
            );

            rgbLabel.setText(
                "RGB: " + getRGB(izabranaBoja)
            );

        } catch (AWTException | RuntimeException ex) {

            zaustavi("Greska pri ocitavanju boje!");

        }
    }

    private void pokreni(JPanel panel) {

        timer = new Timer(100, _ -> {
            ocitajBoju(panel);
        });

        timer.start();

        kontrola.setText("Zaustavi (F8)");
        kontrola.setBackground(new Color(220, 38, 38));

        status.setForeground(Color.GREEN);

        status.setText("Pomerite mis izvan prozora!");
    }

    private void zaustavi(String poruka) {

        if (timer != null) {

            timer.stop();
            timer = null;
        }

        kontrola.setText("Pokreni (F8)");
        kontrola.setBackground(new Color(37, 99, 235));

        status.setForeground(Color.WHITE);
        status.setText(poruka);
    }

    private void kopiraj(String tekst) {

        if (izabranaBoja == null) {

            status.setForeground(Color.RED);
            status.setText("Prvo izaberite boju!");

            return;
        }

        try {

            StringSelection selekcija =
                new StringSelection(tekst);

            Toolkit.getDefaultToolkit()
                .getSystemClipboard()
                .setContents(selekcija, null);

            status.setForeground(Color.GREEN);
            status.setText("Kod boje je kopiran!");

        } catch (IllegalStateException ex) {

            status.setForeground(Color.RED);
            status.setText("Kopiranje nije uspelo!");

        }
    }

    @Override
    public JPanel kreirajPanel() {

        JPanel panel = new JPanel(new GridBagLayout());

        panel.setBackground(pozadina);

        JPanel kartica = new JPanel(
            new BorderLayout(0, 15)
        );

        kartica.setPreferredSize(
            new Dimension(450, 460)
        );

        kartica.setBackground(karticaBoja);

        kartica.setBorder(
            BorderFactory.createEmptyBorder(
                25, 25, 25, 25
            )
        );

        prikazBoje = new JPanel();

        prikazBoje.setBackground(
            izabranaBoja != null
            ? izabranaBoja
            : pozadina
        );

        prikazBoje.setPreferredSize(
            new Dimension(400, 130)
        );

        JPanel informacije = new JPanel(
            new GridLayout(0, 1, 0, 10)
        );

        informacije.setOpaque(false);

        hexLabel = new JLabel(
            izabranaBoja == null
            ? "HEX: ---"
            : "HEX: " + getHex(izabranaBoja)
        );

        hexLabel.setForeground(Color.WHITE);

        hexLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        rgbLabel = new JLabel(
            izabranaBoja == null
            ? "RGB: ---"
            : "RGB: " + getRGB(izabranaBoja)
        );

        rgbLabel.setForeground(Color.WHITE);

        rgbLabel.setFont(
            new Font("Segoe UI", Font.BOLD, 20)
        );

        JButton kopirajHex = new JButton("Kopiraj HEX");
        JButton kopirajRGB = new JButton("Kopiraj RGB");

        JButton[] dugmad = {
            kopirajHex, kopirajRGB
        };

        for (JButton dugme : dugmad) {

            dugme.setBackground(
                new Color(55, 65, 81)
            );

            dugme.setForeground(Color.WHITE);
            dugme.setFocusPainted(false);
        }

        kontrola = new JButton("Pokreni (F8)");

        kontrola.setBackground(
            new Color(37, 99, 235)
        );

        kontrola.setForeground(Color.WHITE);
        kontrola.setFocusPainted(false);

        status = new JLabel("Status: Spreman");
        status.setForeground(Color.WHITE);

        kontrola.addActionListener(_ -> {

            if (timer != null && timer.isRunning()) {

                zaustavi("Boja je sacuvana!");

            } else {

                pokreni(panel);
            }
        });

        kopirajHex.addActionListener(_ -> {

            kopiraj(
                izabranaBoja == null
                ? ""
                : getHex(izabranaBoja)
            );
        });

        kopirajRGB.addActionListener(_ -> {

            kopiraj(
                izabranaBoja == null
                ? ""
                : getRGB(izabranaBoja)
            );
        });

        panel.getInputMap(
            JComponent.WHEN_IN_FOCUSED_WINDOW
        ).put(
            KeyStroke.getKeyStroke("F8"),
            "toggle"
        );

        panel.getActionMap().put(
            "toggle",
            new AbstractAction() {

                @Override
                public void actionPerformed(ActionEvent e) {

                    kontrola.doClick();

                }
            }
        );

        panel.addHierarchyListener(e -> {

            if ((e.getChangeFlags()
                    & HierarchyEvent.SHOWING_CHANGED) != 0
                    && !panel.isShowing()) {

                zaustavi("Status: Spreman");
            }
        });

        informacije.add(hexLabel);
        informacije.add(kopirajHex);
        informacije.add(rgbLabel);
        informacije.add(kopirajRGB);
        informacije.add(kontrola);
        informacije.add(status);

        kartica.add(prikazBoje, BorderLayout.NORTH);
        kartica.add(informacije, BorderLayout.CENTER);

        panel.add(kartica);

        return panel;
    }
}

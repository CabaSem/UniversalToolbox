package toolbox;

import javax.swing.JPanel;

public abstract class Alat implements Izvrsivo {

    private String naziv;

    public Alat(String naziv) {
        setNaziv(naziv);
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null || naziv.isBlank()) {
            throw new IllegalArgumentException(
                "Naziv alata ne sme biti prazan!"
            );
        }

        this.naziv = naziv;
    }

    @Override
    public abstract JPanel kreirajPanel();
}
package Sprint1.Inlämmningsuppgift1;

// Klass för köttätande växter
// Ärver från Växt och använder interface Vätskebehov

public class KöttätandeVäxt extends Växt {
    private static final double BASMÄNGD = 0.1;               // liter per dag
    private static final double TILLÄGG_PER_METER = 0.2;      // liter per meter
    private static final String VÄTSKETYP = "proteindryck";

    public KöttätandeVäxt(String namn, double höjd) {
        super(namn, höjd); // anropar basklassens konstruktor
    }

    // Beräknar hur mycket vätska växten behöver per dag
    public double beräknaVätskemängd() {
        return BASMÄNGD + (höjd * TILLÄGG_PER_METER);
    }

    // Returnerar vilken typ av vätska växten behöver
    public String hämtaVätsketyp() {
        return VÄTSKETYP;
    }
}

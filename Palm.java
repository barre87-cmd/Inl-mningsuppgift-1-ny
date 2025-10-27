package Sprint1.Inlämmningsuppgift1;


// Klass för palmväxter
// Denna klass ärver från Växt och använder interface Vätskebehov via basklassen

public class Palm extends Växt {
    private static final double VATTEN_PER_METER = 0.5;       // liter per meter
    private static final String VÄTSKETYP = "kranvatten";

    public Palm(String namn, double höjd) {
        super(namn, höjd); // anropar basklassens konstruktor
    }

    // Beräknar hur mycket vatten palmen behöver per dag
    public double beräknaVätskemängd() {
        return höjd * VATTEN_PER_METER;
    }

    // Returnerar vilken typ av vätska palmen behöver
    public String hämtaVätsketyp() {
        return VÄTSKETYP;
    }
}

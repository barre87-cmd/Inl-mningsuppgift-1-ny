package Sprint1.Inlämmningsuppgift1;


// Klass för kaktusar
// Ärver från Växt och använder interface Vätskebehov

public class Kaktus extends Växt {
    private static final double VATTENMÄNGD = 0.02;            // 2 cl = 0.02 liter
    private static final String VÄTSKETYP = "mineralvatten";

    public Kaktus(String namn, double höjd) {
        super(namn, höjd); // anropar basklassens konstruktor
    }

    // Returnerar konstant vätskemängd (samma för alla kaktusar)
    public double beräknaVätskemängd() {
        return VATTENMÄNGD;
    }

    // Returnerar typ av vätska kaktusen behöver
    public String hämtaVätsketyp() {
        return VÄTSKETYP;
    }
}

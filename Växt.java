package Sprint1.Inlämmningsuppgift1;


// Abstrakt basklass för alla växter
// Klassen implementerar interface 'Vätskebehov'
// Här används både ARV och INTERFACE

public abstract class Växt implements Vätskebehov {
    protected final String namn;
    protected final double höjd;

    // Konstruktor: varje växt har ett namn och en höjd (i meter)
    public Växt(String namn, double höjd) {
        this.namn = namn;
        this.höjd = höjd;
    }

    // Returnerar växtens namn
    public String getNamn() {
        return namn;
    }
}

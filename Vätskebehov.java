package Sprint1.Inlämmningsuppgift1;



// Interface som används av alla växter
// Alla växter måste kunna beräkna hur mycket vätska de behöver
// och kunna tala om vilken typ av vätska de ska ha.
public interface Vätskebehov {
    double beräknaVätskemängd();     // Returnerar vätskemängd i liter
    String hämtaVätsketyp();         // Returnerar typ av vätska (t.ex. kranvatten)
}

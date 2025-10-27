package Sprint1.Inlämmningsuppgift1;

import javax.swing.*;

// Huvudklass för programmet
// Här används POLYMORFISM: alla växter behandlas som Växt,
//    även om de i själva verket är olika underklasser (Palm, Kaktus, etc.)

public class Växthotell {

    public static void main(String[] args) {
        // Skapar en lista (array) med alla växter som bor på hotellet
        Växt[] växter = {
                new Kaktus("Igge", 0.2),
                new Palm("Laura", 5.0),
                new KöttätandeVäxt("Meatloaf", 0.7),
                new Palm("Olof", 1.0)
        };

        // Fråga användaren vilken växt som ska få vätska
        String input = JOptionPane.showInputDialog("Vilken växt ska få vätska?");
        if (input == null) return; // Avsluta om användaren trycker Avbryt

        String söktNamn = input.trim().toLowerCase();
        boolean hittad = false;

        // Gå igenom alla växter och jämför namn
        for (Växt växt : växter) {
            // jämför namn (gör om till lowercase för att ignorera stora/små bokstäver)
            if (växt.getNamn().toLowerCase().equals(söktNamn)) {
                double mängd = växt.beräknaVätskemängd(); // polymorf metodanrop
                String vätsketyp = växt.hämtaVätsketyp(); // polymorf metodanrop

                String meddelande = växt.getNamn() + " ska få " +
                        String.format("%.2f", mängd) + " liter " + vätsketyp + ".";

                JOptionPane.showMessageDialog(null, meddelande);
                hittad = true;
                break;
            }
        }

        // Om växten inte hittades i listan
        if (!hittad) {
            JOptionPane.showMessageDialog(null, "Växten finns inte på hotellet.");
        }
    }
}

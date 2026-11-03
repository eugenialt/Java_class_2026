    void main() {
        String inputTempolimit = IO.readln("? Tempolimit (km/h): ");
        int tempolimit = Integer.parseInt(inputTempolimit);
        String inputGeschwindigkeit = IO.readln("? Geschwindigkeit (km/h): ");
        int geschwindigkeit = Integer.parseInt(inputGeschwindigkeit);
        double prozent = 10;
        double toleranz = tempolimit * ((prozent + 100) / 100);
        int differenzGeschwindigkeit = (int)(geschwindigkeit - toleranz);

        if (geschwindigkeit <= toleranz) {
            IO.println("keine Geschwindigkeitsuebertretung");
            IO.println("kein Raser!");
        } else if (differenzGeschwindigkeit <= 70) {
            IO.println("Geschwindigkeitsuebertretung um " + differenzGeschwindigkeit + " km/h");
            IO.println("kein Raser!");
        } else {
            IO.println("Geschwindigkeitsuebertretung um " + differenzGeschwindigkeit + " km/h");
            IO.println("Achtung Raser!");
        }
    }

    /*Dieses Programm prüft, ob ein Fahrer das Tempolimit überschritten hat. Zuerst lesen wir das Limit und die gefahrene Geschwindigkeit als Text ein und wandeln sie mit Integer.parseInt in ganze Zahlen (int) um, damit wir damit rechnen können. Im nächsten Schritt berechnen wir eine Toleranz von 10 Prozent. Dafür nutze ich den Datentyp double, da bei der Berechnung Kommazahlen entstehen. Die Differenz zwischen der Geschwindigkeit und der Toleranzgrenze wandle ich per Type-Cast (int) wieder in eine glatte Zahl um. Am Ende wertet eine if-else-Struktur die Daten aus: Bleibt man innerhalb der Toleranz, passiert nichts. Bei einer Überschreitung von bis zu 70 km/h greift das else if für eine normale Übertretung, und alles, was darüber liegt, fällt in den else-Block und wird auf der Konsole als 'Raser' gemeldet.*/
void main(){
    final int mindestalter = 18;
    final int schrittenAnzahl = 10000;
    IO.println("Mindestalter für das Trainingsziel: "+ mindestalter);
    IO.println("Schrittziel: " + schrittenAnzahl);
    String name = IO.readln("? Name: ");
    int alter = Integer.parseInt(IO.readln("? Alter: "));
    int schritte = Integer.parseInt(IO.readln("? Schritte: "));

    int schritteZiel = schrittenAnzahl;

    if (alter < mindestalter) {
        int altDiff = mindestalter - alter;
        int prozentAnteil = 100 - 5 * altDiff;
        schritteZiel = (schrittenAnzahl * prozentAnteil )/100;
        int diffSchritte = schrittenAnzahl - schritteZiel;

        if (schritte >= schritteZiel){
            IO.println("Schrittziel aufgrund des Alters um " + diffSchritte + " auf " + schritteZiel+ " adaptiert.");
            IO.println("Schrittziel mit "+ schritte +" Schritten ohne zusätzliches Training erreicht.");
        } else {
            IO.println("Schrittziel aufgrund des Alters um " + diffSchritte + " auf " + schritteZiel+ " adaptiert.");
            IO.println("Schrittziel mit " + schritte+ " Schritten ohne zusätzliches Training nicht erreicht.");
        }

    } else if (alter >= mindestalter && schritte >= schrittenAnzahl) {
        IO.println("Schrittziel mit " + schritte +" Schritten ohne zusätzliches Training erreicht.");
    } else {
        IO.println("Schrittziel mit "+ schritte+  " Schritten ohne zusätzliches Training nicht erreicht.");
    }

    int trainingSchritte = Integer.parseInt(IO.readln("? Schritte pro Trainingsrunde: "));
    int runde = 0;
    int zusatzSchritte = 0;

    while (schritte < schritteZiel){
        schritte = schritte + trainingSchritte;
        zusatzSchritte = zusatzSchritte + trainingSchritte;
        runde += 1;
        IO.println("Runde " + runde + " : " + schritte + " Schritte.");
    }

    final int intensiv = 2500;
    final int leicht = 1500;

    if (runde > 0) {
        if (zusatzSchritte < leicht){
            IO.println("Leichtes Training (" + zusatzSchritte +  " Schritte in "+runde + " Runden).");
        } else if ( zusatzSchritte >= leicht && zusatzSchritte< intensiv){
            IO.println("Moderates Training (" + zusatzSchritte + " Schritte in " + runde + " Runden).");
        } else {
            IO.println("Intensives Training (" + zusatzSchritte + " Schritte in " + runde + " Runden).");
        }
        IO.println("Schrittziel durch " + runde + " zusätzliche Trainingsrunden erreicht: " + schritte);
    } else {
        IO.println("Schrittziel ohne zusätzliche Trainingsrunden erreicht: " + schritte);
    }
}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Preise werden in Cent gespeichert, damit auch Beträge wie 2,50 Euro genau berechnet werden.
        int gesamtsummeCent = 0;
        int auswahl = -1;

        System.out.println("Willkommen im Einkaufsshop!");

        while (auswahl != 0) {
            System.out.println();
            System.out.println("1. Apfel  - 1,00 Euro");
            System.out.println("2. Brot   - 3,00 Euro");
            System.out.println("3. Milch  - 2,00 Euro");
            System.out.println("4. Käse   - 2,50 Euro");
            System.out.println("5. Nudeln - 2,00 Euro");
            System.out.println("6. Saft   - 1,20 Euro + 0,50 Euro Pfand");
            System.out.println("0. Einkauf beenden");
            System.out.print("Welche Produktnummer möchtest du kaufen? ");

            auswahl = sc.nextInt();

            if (auswahl == 0) {
                System.out.println("Einkauf beendet.");
            } else if (auswahl >= 1 && auswahl <= 6) {
                String produkt = "";
                int preisCent = 0;
                int pfandCent = 0;

                if (auswahl == 1) {
                    produkt = "Apfel";
                    preisCent = 100;
                } else if (auswahl == 2) {
                    produkt = "Brot";
                    preisCent = 300;
                } else if (auswahl == 3) {
                    produkt = "Milch";
                    preisCent = 200;
                } else if (auswahl == 4) {
                    produkt = "Käse";
                    preisCent = 250;
                } else if (auswahl == 5) {
                    produkt = "Nudeln";
                    preisCent = 200;
                } else {
                    produkt = "Saft";
                    preisCent = 120;
                    pfandCent = 50;
                }

                System.out.print("Welche Menge möchtest du kaufen? ");
                int menge = sc.nextInt();

                if (menge > 0) {
                    int zeilensummeCent = (preisCent + pfandCent) * menge;
                    gesamtsummeCent = gesamtsummeCent + zeilensummeCent;

                    System.out.println(menge + " Stück " + produkt
                            + " kosten " + String.format("%.2f", zeilensummeCent / 100.0) + " Euro.");
                    System.out.println("Bisherige Gesamtsumme: "
                            + String.format("%.2f", gesamtsummeCent / 100.0) + " Euro.");
                } else {
                    System.out.println("Die Menge muss größer als 0 sein.");
                }
            } else {
                System.out.println("Unbekannte Auswahl.");
            }
        }

        System.out.println();
        System.out.println("----- Einkaufsbon -----");
        System.out.println("Zwischensumme: " + String.format("%.2f", gesamtsummeCent / 100.0) + " Euro");
        System.out.println("Zu bezahlen: " + String.format("%.2f", gesamtsummeCent / 100.0) + " Euro.");
        System.out.println("Danke für deinen Einkauf!");
        sc.close();
    }
}

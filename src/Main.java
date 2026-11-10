import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int gesamtsumme = 0;
        int auswahl = -1;

        System.out.println("Willkommen im Einkaufsshop!");

        while (auswahl != 0) {
            System.out.println();
            System.out.println("1. Apfel - 1 Euro");
            System.out.println("2. Brot  - 3 Euro");
            System.out.println("3. Milch - 2 Euro");
            System.out.println("0. Einkauf beenden");
            System.out.print("Welche Produktnummer möchtest du kaufen? ");

            auswahl = sc.nextInt();

            if (auswahl == 0) {
                System.out.println("Einkauf beendet.");
            } else if (auswahl >= 1 && auswahl <= 3) {
                String produkt = "";
                int preis = 0;

                if (auswahl == 1) {
                    produkt = "Apfel";
                    preis = 1;
                } else if (auswahl == 2) {
                    produkt = "Brot";
                    preis = 3;
                } else {
                    produkt = "Milch";
                    preis = 2;
                }

                System.out.print("Welche Menge möchtest du kaufen? ");
                int menge = sc.nextInt();

                if (menge > 0) {
                    int zeilensumme = preis * menge;
                    gesamtsumme = gesamtsumme + zeilensumme;

                    System.out.println(menge + " Stück " + produkt
                            + " kosten " + zeilensumme + " Euro.");
                    System.out.println("Bisherige Gesamtsumme: "
                            + gesamtsumme + " Euro.");
                } else {
                    System.out.println("Die Menge muss größer als 0 sein.");
                }
            } else {
                System.out.println("Unbekannte Auswahl.");
            }
        }

        System.out.println("Zu bezahlen: " + gesamtsumme + " Euro.");
        sc.close();
    }
}
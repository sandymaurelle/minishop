import java.util.Scanner;

public class Minishop {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        double gesamtpreis = 0;
        int wahl = 0;
        double wasser = 0;
        double brot = 0;
        double milch = 0;
        double schoko = 0;
        double beitrag = 0;

        while(wahl != 7){
            System.out.println("======Willkommen in Mini-Shop=====");
            System.out.println("1. Wasser Kaufen    -1.50 €");
            System.out.println("2. Brot kaufen      -2.50 €");
            System.out.println("3.Milch kaufen      -1.80 €");
            System.out.println("4. Schocolade kaufen   -3.00 €");
            System.out.println("5. Gesamtpreis anzeigen");
            System.out.println("6. Bezhalen");
            System.out.println("7. Program beenden");
            System.out.println("===================================");

            System.out.println("Bitte treffen sie einen Auswahl: ");
            wahl = scanner.nextInt();

            if(wahl == 1){
                System.out.println("Wie viel flasche Wasser möchten sie Kaufen: ");
                wasser = scanner.nextFloat();
                wasser = wasser * 1.50;
                System.out.println("Total beitag ist: " + wasser + " €");
            }

            else if(wahl == 2){
                System.out.println("Wie viel Brot möchten sie Kaufen: ");
                brot = scanner.nextFloat();
                brot = brot * 2.50;
                System.out.println("Total beitag ist: " + brot + " €");
            }

            else if(wahl == 3){
                System.out.println("Wie viel flasche Milch möchten sie Kaufen: ");
                milch = scanner.nextFloat();
                milch = milch * 1.80;
                System.out.println("Total beitag ist: " + milch + " €");
            }

            else if(wahl == 4){
                System.out.println("Wie viel Schokolade möchten sie Kaufen: ");
                schoko = scanner.nextFloat();
                schoko = schoko * 3.00;
                System.out.println("Total beitag ist: " + schoko + " €");
            }

            else if(wahl == 5){
                gesamtpreis = wasser + brot + milch + schoko;
                if(gesamtpreis == 0){
                    System.out.println("Ihre Warrenkorb ist leer");
                }
                else{
                    System.out.println("Ihre gesamte Beitrag ist " + gesamtpreis + "€");
                }

            }

            else if(wahl == 6){
                System.out.println("Gesamte Beitrag: " + gesamtpreis);
                System.out.println("gezahlter Beitrag: ");
                beitrag = scanner.nextFloat();
                if(beitrag >= gesamtpreis){
                    double rückgeld = beitrag - gesamtpreis;
                    System.out.println("Zahlung erfolgreich!");
                    System.out.println("Rückgeld: " + rückgeld + " €");
                    System.out.println("Vielen Dank für ihren Einkauf!");
                }
                else{
                    System.out.println("Unzureichendes Beitrag");
                }

            }

            else if(wahl == 7){
                System.out.println("Vielen Dank für ihren Besuch!");
                System.out.println("Program wird beendet!");
            }

            else{
                System.out.println("Ungültiger Auswahl!");
            }
        }
    }
}
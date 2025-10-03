import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        DomaciAsistent asistent = new DomaciAsistent(scanner);

        while (true) {
            System.out.println("*********************************************");
            System.out.println("--- Domácí Asistent Menu ---");
            System.out.println("1. Přidat nové zařízení");
            System.out.println("2. Odebrat zařízení");
            System.out.println("3. Vypisovat zařízení");
            System.out.println("4. Zapnout všechna zařízení");
            System.out.println("5. Vypnout všechna zařízení");
            System.out.println("6. Přehrát na všech službách");
            System.out.println("7. Ovládání termostatu");
            System.out.println("8. Vypis vsech zapnutych");
            System.out.println("9. Zmena zarizeni");
            System.out.println("10. Konec");
            System.out.println("*********************************************");
            System.out.print("Vyberte možnost: ");

            int volba = scanner.nextInt();
            scanner.nextLine(); // consume newline
            switch (volba) {
                case 1:
                    asistent.pridejZarizeni();
                    System.out.println("________________________________________");

                    break;
                case 2:
                    asistent.odeberZarizeni();
                    System.out.println("________________________________________");
                    break;
                case 3:

                    asistent.vypis();
                    System.out.println("________________________________________");
                    break;
                case 4:
                    asistent.zapniVse();
                    System.out.println("________________________________________");
                    break;
                case 5:
                    asistent.vypniVse();
                    System.out.println("________________________________________");
                    break;
                case 6:
                    asistent.prehratNaVsechSluzbach();
                    System.out.println("________________________________________");
                    break;
                case 7:
                    asistent.ovladaniTermostatu();
                    System.out.println("________________________________________");
                    break;
                case 8:
                    asistent.vypisZapnutaZarizeni();
                    System.out.println("________________________________________");
                    break;
                case 9:
                    asistent.zmenaNazevZarizeni();
                    System.out.println("________________________________________");
                    break;
                case 10:
                    System.out.println("Konec programu.");
                    System.out.println("________________________________________");
                    return;
                default:
                    System.out.println("Neplatná volba, zkuste to znovu.");
            }
        }
    }
}
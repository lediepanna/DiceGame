import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Dice dice = new Dice();
        // Välkomstmeddelande
        System.out.println("==================================");
        System.out.println("   VÄLKOMMEN TILL TÄRNINGSPELET!  ");
        System.out.println("==================================");
        System.out.println("Spelet går ut på att slå tärningen och samla poäng.");
        System.out.println("Den spelare med flest poäng efter två slag vinner.\n");
        // Skapa spelare
        System.out.print("Ange förnamn för Spelare 1: ");
        String förnamn1 = scanner.nextLine();
        System.out.print("Ange efternamn för Spelare 1: ");
        String efternamn1 = scanner.nextLine();
        Player player1 = new Player(förnamn1, efternamn1);

        System.out.print("Ange förnamn för Spelare 2: ");
        String förnamn2 = scanner.nextLine();
        System.out.print("Ange efternamn för Spelare 2: ");
        String efternamn2 = scanner.nextLine();
        Player player2 = new Player(förnamn2, efternamn2);

        System.out.println("\nSkriv 'play' för att spela eller 'quit' för att avsluta");
        while(true) {
            System.out.print("> ");
            String command = scanner.nextLine().trim().toLowerCase();
            if(command.equals("quit")) {
                System.out.println("Programmet avslutas");
                break;
            } else if(command.equals("play")) {
                player1.resetScore();
                player2.resetScore();
                // Varje spelare slår tärningen 2 gånger
                for(int i = 0; i < 2; i++) {
                    int roll1 = dice.roll();
                    player1.addToScore(roll1);
                    System.out.println(player1.getFullName() + " slog " + roll1);

                    int roll2 = dice.roll();
                    player2.addToScore(roll2);
                    System.out.println(player2.getFullName() + " slog " + roll2);
                }
                // Visa total poäng
                System.out.println("\n" + player1.getFullName() + " total poäng: " + player1.getScore());
                System.out.println(player2.getFullName() + " total poäng: " + player2.getScore());

                // Bestäm vinnare
                if(player1.getScore() > player2.getScore()) {
                    System.out.println("Vinnare: " + player1.getFullName());
                } else if(player2.getScore() > player1.getScore()) {
                    System.out.println("Vinnare: " + player2.getFullName());
                } else {
                    System.out.println("Oavgjort!");
                }

            } else {
                System.out.println("Ogiltigt kommando, försök igen.");
            }
        }

        scanner.close();
    }
}

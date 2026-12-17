import java.util.Random;
import java.util.Scanner;

public class BATO2XPICK {

    static Scanner input = new Scanner(System.in);
    static Random random = new Random();

    static String[] choices = {"BATO", "PAPEL", "GUNTING"};

    public static void main(String[] args) {

        boolean playAgain = true;

        System.out.println("=================================");
        System.out.println("       BATOBATO PICK!");
        System.out.println("       THE FINAL SHOWDOWN");
        System.out.println("=================================");

        while (playAgain) {

            System.out.print("\nEnter your name: ");
            String name = input.nextLine();

            int playerScore = 0;
            int computerScore = 0;

            int[] history = new int[4];

            System.out.println("\nWelcome, " + name + "!");
            System.out.println("Defeat the AI to become the champion!");

            for (int round = 1; round <= 5; round++) {

                System.out.println("\n========== ROUND " + round + " ==========");

                if (round == 5) {
                    System.out.println("\n!!! PLOT TWIST !!!");
                    System.out.println("AI: I have been studying your moves!");
                    System.out.println("AI: I know your favorite choice!");
                }

                System.out.println("\nChoose your move:");
                System.out.println("[1] BATO");
                System.out.println("[2] PAPEL");
                System.out.println("[3] GUNTING");

                int playerChoice = 0;

                while (playerChoice < 1 || playerChoice > 3) {
                    System.out.print("Your choice: ");

                    if (input.hasNextInt()) {
                        playerChoice = input.nextInt();

                        if (playerChoice < 1 || playerChoice > 3) {
                            System.out.println("Choose only 1, 2, or 3!");
                        }
                    } else {
                        System.out.println("Invalid input!");
                        input.next();
                    }
                }

                int computerChoice;

                if (round < 5) {
                    // Normal random AI
                    computerChoice = random.nextInt(3);
                    history[round - 1] = playerChoice - 1;

                } else {
                    // AI predicts the player's most used move
                    int[] frequency = new int[3];

                    for (int i = 0; i < 4; i++) {
                        frequency[history[i]]++;
                    }

                    int mostUsed = 0;

                    for (int i = 1; i < 3; i++) {
                        if (frequency[i] > frequency[mostUsed]) {
                            mostUsed = i;
                        }
                    }

                    // Find the player's most used move
                    // and choose its counter
                    if (mostUsed == 0) {
                        computerChoice = 1; // Papel beats Bato
                    } else if (mostUsed == 1) {
                        computerChoice = 2; // Gunting beats Papel
                    } else {
                        computerChoice = 0; // Bato beats Gunting
                    }
                }

                System.out.println("\nYou chose: "
                        + choices[playerChoice - 1]);

                System.out.println("Computer chose: "
                        + choices[computerChoice]);

                // Determine winner
                if (playerChoice - 1 == computerChoice) {
                    System.out.println("\nIT'S A DRAW!");
                } else if (
                    (playerChoice == 1 && computerChoice == 2) ||
                    (playerChoice == 2 && computerChoice == 0) ||
                    (playerChoice == 3 && computerChoice == 1)
                ) {
                    System.out.println("\nCOMPUTER WINS THIS ROUND!");
                    computerScore++;
                } else {
                    System.out.println("\nYOU WIN THIS ROUND!");
                    playerScore++;
                }

                System.out.println("\n---------- SCORE ----------");
                System.out.println(name + ": " + playerScore);
                System.out.println("Computer: " + computerScore);
            }

            // Final result
            System.out.println("\n=================================");
            System.out.println("          GAME OVER!");
            System.out.println("=================================");

            if (playerScore > computerScore) {
                System.out.println("CONGRATULATIONS, " + name + "!");
                System.out.println("YOU DEFEATED THE AI!");
            } else if (computerScore > playerScore) {
                System.out.println("THE AI HAS DEFEATED YOU!");
                System.out.println("Better luck next time!");
            } else {
                System.out.println("IT'S A FINAL DRAW!");
            }

            System.out.println("\nFinal Score:");
            System.out.println(name + ": " + playerScore);
            System.out.println("Computer: " + computerScore);

            System.out.print("\nPlay again? (Y/N): ");
            String answer = input.next();

            input.nextLine();

            if (!answer.equalsIgnoreCase("Y")) {
                playAgain = false;
            }
        }

        System.out.println("\nThank you for playing BATOBATO PICK!");
        input.close();
    }
}
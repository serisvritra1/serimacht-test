import java.util.Random;
import java.util.Scanner;

public class Lios {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        String[] jokenpo = {"Rock", "Paper", "Scissors"};

        String choiceRan = jokenpo[random.nextInt(0, 2)];
        String YorN = "yes";
        boolean keepPlaying = true;
        boolean valid = true;

        do {
            String choice = "";

                System.out.println("Make your move (rock, paper or scissors): ");
                choice = scanner.nextLine();


                if (!choice.equalsIgnoreCase("Rock") &&
                        !choice.equalsIgnoreCase("Paper") &&
                        !choice.equalsIgnoreCase("Scissors")) {
                    System.out.println("Invalid choice");
                    continue;
                }
            System.out.println("Your opponent choose: "+ choiceRan);
            if (choice.equalsIgnoreCase(choiceRan)) {
                System.out.println("**********");
                System.out.println("Draw");
                System.out.println("**********");
            } else if ((choiceRan.equalsIgnoreCase("rock") && choice.equalsIgnoreCase("paper")) ||
                    (choiceRan.equalsIgnoreCase("paper") && choice.equalsIgnoreCase("scissors")) ||
                    (choiceRan.equalsIgnoreCase("scissors") && choice.equalsIgnoreCase("rock"))) {
                System.out.println("**********");
                System.out.println("You won");
                System.out.println("**********");
            } else {
                System.out.println("**********");
                System.out.println("You lost");
                System.out.println("**********");
            }


            System.out.print("Do you wanna play again? ");
            YorN = scanner.nextLine();

            if (YorN.equalsIgnoreCase("no")) {
                System.out.println("G O O D B Y E . . .");

            }
        }while (YorN.equalsIgnoreCase("yes")) ;
    }
}
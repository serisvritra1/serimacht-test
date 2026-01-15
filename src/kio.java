import java.io.IOException;
import java.util.Random;
import java.util.Scanner;

public class kio {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int balance = 100;
        int bet;
        double payout;
        String[] Row;
        String playAgain;

        System.out.println("-------------------------");
        System.out.println(" Welcome to Java Slots");
        System.out.println("Symbols: 🍋 🍒 🍉 🔔 💎");
        System.out.println("-------------------------");

        while (balance > 0) {
            System.out.println("Current balance $" + balance);
            System.out.print("Place your bet amount: ");
            bet = scanner.nextInt();
            scanner.nextLine();

            if (bet > balance) {
                System.out.println("Insufficient funds");
                continue;
            } else if (bet <= 0) {
                System.out.println("Bet must be greater than 0");
                continue;
            } else {
                balance -= bet;
                System.out.println("$" + balance);
            }

            System.out.println("Spinning... ");
            Row = spinRow();
            printRow(Row);
            payout = getPayout(Row, bet);

            if (payout > 0) {
                System.out.printf("You won $%,.2f\n", payout);
                balance += payout;
            } else {
                System.out.println("Sorry you lost this round");
            }

            System.out.print("Do you want to play again?: (y/n)");
            playAgain = scanner.nextLine();

            if (!playAgain.equalsIgnoreCase("Y")){
                try {

                    var clearCommand = System.getProperty("os.name").contains("Windows")

                            ? new ProcessBuilder("cmd", "/c", "cls")

                            : new ProcessBuilder("clear");

                    clearCommand.inheritIO().start().waitFor();
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }

                break;
            }
        }

        System.out.println("GAME OVER! Your final balance is $" + balance);


        scanner.close();
    }

    static String[] spinRow() {

        String[] symbols = {"🍋", "🍒", "🍉", "🔔", "💎"};
        String[] row = new String[3];
        Random random = new Random();


        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];

        }

        return row;
    }

    static void printRow(String[] rpw) {
        System.out.println("***************");
        System.out.println(" " + String.join(" | ", rpw));
        System.out.println("***************");
    }

    static double getPayout(String[] row, int bet) {

        if (row[0].equals(row[1]) && row[1].equals(row[2])) {
            return switch (row[0]) {
                case "🍋" -> bet * 2.5;
                case "🍒" -> bet * 6.4;
                case "🍉" -> bet * 8.5;
                case "🔔" -> bet * 14.8;
                case "💎" -> bet * 27.9;
                default -> 0;
            };

        } else if (row[0].equals(row[1])) {
            return switch (row[0]) {
                case "🍋" -> bet * 1.4;
                case "🍒" -> bet * 3.1;
                case "🍉" -> bet * 3.9;
                case "🔔" -> bet * 4.2;
                case "💎" -> bet * 7.8;
                default -> 0;
            };
        }else if (row[1].equals(row[2])) {
            return switch (row[1]) {
                case "🍋" -> bet * 1.7;
                case "🍒" -> bet * 3.9;
                case "🍉" -> bet * 4.8;
                case "🔔" -> bet * 6.7;
                case "💎" -> bet * 12.8;
                default -> 0;
            };
        } else if (row[0].equals(row[2])) {
            return switch (row[1]) {
                case "🍋" -> bet * 1.2;
                case "🍒" -> bet * 3.0;
                case "🍉" -> bet * 3.4;
                case "🔔" -> bet * 4.7;
                case "💎" -> bet * 5.8;
                default -> 0;
            };
        } else {
            return 0;
        }
    }
}

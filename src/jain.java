import java.util.Arrays;
import java.util.Scanner;

public class jain {
    public static void main(String[] args){

        String[] questions = {  "What is the main function of a router?",
                                "Which part of the computer is considered the brain?",
                                "What year was Facebook launched?",
                                "Who is known as the father of computer?",
                                "What was the first programming language?"};

        String[][] Options = {  {"1. Storing files", "2. Encrypting data", "3. Directing internet traffic", "4. Managing password"},
                                {"1. CPU", "2. Hard Drive", "3. RAM","4. GPU"},
                                {"1. 2000", "2. 2004", "3. 2006","4. 2008"},
                                {"1. Steve Jobs", "2. Bill Gates", "3. Alan Turing","4. Charles Babbage"},
                                {"1. Cobbol", "2. C", "3. Fortran","4. Assembly"}};

        int[] answer = {3, 1, 2, 4, 3};
        int score = 0;
        int guess;
        int[][] wrong = {{},
                {},
                {},
                {},
                {}};

        Scanner scanner = new Scanner(System.in);

        System.out.println("*********************************");
        System.out.println("  Welcome to the java quiz game ");
        System.out.println("*********************************");

        for (int i = 0; i < questions.length; i++){
            System.out.println(questions[i]);

            for (String option : Options[i]){
                    System.out.println(option);
            }
            System.out.print("Choose the correct one: ");
            guess = scanner.nextInt();

            if(guess == answer[i]){
                score++;
                System.out.println("\n****************************");
                System.out.println("\n      Correct Answer!");
                System.out.println();
                System.out.println("      Your Score is " + score + "/" + questions.length);
                System.out.println("\n****************************\n");
            } else {
                System.out.println("\n****************************");
                System.out.println("\n        Wrong Answer!");
                System.out.println();
                System.out.println("        Your Score is " + score + "/" + questions.length);
                System.out.println("\n****************************\n");


            }
            if (score == 5){
                System.out.println("____________________________________________");
                System.out.println("   Congratulations You did it    ");
                System.out.println("   You answered 5/5 questions correctly!");
                System.out.println("____________________________________________");
            } else if (score == 4) {
                System.out.println("____________________________________________");
                System.out.println("   Congratulations You did it    ");
                System.out.println("   You answered 4/5 questions correctly!");
                System.out.println("____________________________________________");

            }else if (score == 3) {
                System.out.println("____________________________________________");
                System.out.println("   Congratulations You did it    ");
                System.out.println("   You answered 3/5 questions correctly!");
                System.out.println("____________________________________________");

            }else if (score == 2) {
                System.out.println("____________________________________________");
                System.out.println("   Congratulations You did it    ");
                System.out.println("   You answered 2/5 questions correctly!");
                System.out.println("____________________________________________");

            }else if (score == 1) {
                System.out.println("____________________________________________");
                System.out.println("   Congratulations You did it    ");
                System.out.println("   You answered 1/5 questions correctly!");
                System.out.println("____________________________________________");

            }
        }













        scanner.close();



        }
    }


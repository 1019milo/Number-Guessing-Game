import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println();
        System.out.println("Please select the difficulty level:");
        System.out.println("1. Easy (10 chances)");
        System.out.println("2. Medium (5 chances)");
        System.out.println("3. Hard (3 chances)");
        System.out.println();
        System.out.print("Enter your choice: ");
        int diff = input.nextInt();

        if (diff == 1) {
            System.out.println("Great! You have selected the Easy difficulty level.");
            System.out.println("Let's start the game!");
            System.out.println();
            int answer = 0;
            int attempts = 0;
            int number = numberGen();

            while(answer != number) {
                System.out.print("Enter your guess: ");
                answer = input.nextInt();
                attempts++;

                if (answer == number) {
                    System.out.println("Congratulations! You guessed the correct number in " + attempts + " attempts.");
                }
                else if (answer < number) {
                    System.out.println("Incorrect! The number is greater than " + answer);
                }
                else {
                    System.out.println("Incorrect! The number is less than " + answer);
                }
            }
        }
        input.close();
    }

    public static int numberGen() {
        int gen = (int)(Math.random() * 100 + 1);
        return gen;
    }
}
package mypack;

import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Game {

    private final Difficulty difficulty;
    private final int secretNumber;
    private int attempts;
    private final Scanner scanner;

    public Game(Difficulty difficulty) {
        this.difficulty = difficulty;
        this.scanner = new Scanner(System.in);
        this.secretNumber = generateRandomNumber();
        this.attempts = 0;
    }

    private int generateRandomNumber() {
        Random random = new Random();
        return random.nextInt(difficulty.getMin(), difficulty.getMax() + 1);
    }

    public void start() {

        System.out.println("=== Number Guessing Game ===");
        System.out.println("Range: " + difficulty.getMin() + " - " + difficulty.getMax());
        System.out.println("Max Attempts: " + difficulty.getMaxAttempts());

        while (attempts < difficulty.getMaxAttempts()) {

            int guess = getUserInput();
            attempts++;

            if (guess < secretNumber) {
                System.out.println("Too low!");
            } else if (guess > secretNumber) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct! Attempts: " + attempts);
                return;
            }

            System.out.println("Remaining attempts: " +
                    (difficulty.getMaxAttempts() - attempts));
        }

        System.out.println("Game Over! The number was: " + secretNumber);
    }

    private int getUserInput() {

        while (true) {
            try {
                System.out.print("Enter your guess: ");
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid number!");
                scanner.nextLine();
            }
        }
    }
}
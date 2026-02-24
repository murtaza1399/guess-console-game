package mypack;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Select Difficulty:");
        System.out.println("1 - EASY");
        System.out.println("2 - MEDIUM");
        System.out.println("3 - HARD");

        int choice = scanner.nextInt();
        Difficulty difficulty;

        switch (choice) {
            case 1 -> difficulty = Difficulty.EASY;
            case 2 -> difficulty = Difficulty.MEDIUM;
            case 3 -> difficulty = Difficulty.HARD;
            default -> {
                System.out.println("Invalid choice. Defaulting to EASY.");
                difficulty = Difficulty.EASY;
            }
        }

        Game game = new Game(difficulty);
        game.start();
    }
}
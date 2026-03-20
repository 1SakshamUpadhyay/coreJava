package oops;
import java.util.Random;
import java.util.Scanner;

class Game {
    private int number;
    private int inputn;
    private int noofGuesses;

    // Constructor initializes the random number between 1 and 100
    public Game() {
        Random rc = new Random();
        this.number = rc.nextInt(100) + 1; // +1 to make range 1 to 100
        this.noofGuesses = 0;
    }

    // Method to get the user's input
    public void userInput() {
        System.out.print("Enter your guess: ");
        Scanner sc = new Scanner(System.in);
        inputn = sc.nextInt();
    }

    // Method to check if the guess is correct and give feedback
    public boolean isCorrect() {
        noofGuesses++; // Increment guess count with each attempt
        if (inputn == number) {
            System.out.println("Congratulations! You guessed the correct number in " + noofGuesses + " guesses.");
            return true;
        } else if (inputn > number) {
            System.out.println("Too High");
        } else {
            System.out.println("Too Low");
        }
        return false;
    }
}
public class Skl_33_GuessTheNumber {
    public static void main(String[] args) {
        Game g = new Game();
        boolean isGuessed = false;
        while (!isGuessed) {
            g.userInput();
            isGuessed = g.isCorrect();
        }
    }
}

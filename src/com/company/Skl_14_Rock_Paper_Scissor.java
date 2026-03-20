package com.company;
import java.util.Scanner;
import java.util.Random;

public class Skl_14_Rock_Paper_Scissor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rc = new Random();
        String[] choices = {"Rock", "Paper", "Scissor"};
        boolean humanWon = false;
        while (!humanWon) {
            System.out.println("Enter 0 for Rock, 1 for Paper, or 2 for Scissor:");
            int human = sc.nextInt();
            if (human < 0 || human > 2) {
                System.out.println("Invalid input. Please enter 0, 1, or 2.");
                continue;
            }
            System.out.println("You chose: " + choices[human]);
            int computer = rc.nextInt(3);
            System.out.println("Computer chose: " + choices[computer]);
            if (human == computer) {
                System.out.println("Match Draw. Play again!");
                System.out.println();
                continue;
            }
            if (human == 0 && computer == 2 || human == 1 && computer == 0 || human == 2 && computer == 1) {
                System.out.println("You won!");
                humanWon = true;
            } else {
                System.out.println("Computer won. Try again!");
            }
            System.out.println();
        }
        System.out.println("Game over! You are the winner.");
    }
}

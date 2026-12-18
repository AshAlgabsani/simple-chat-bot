package bot;

import java.util.Scanner;

public class SimpleBot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Introduce the bot
        String botName = "Lucia";
        int botBirthYear = 2026;

        System.out.printf("Hello! My name is %s.%nI was created in %d.%n",
                botName, botBirthYear);

        // Read the user's name
        System.out.println("Please, remind me your name.");
        System.out.print("> ");
        String userName = scanner.nextLine();

        System.out.printf("What a great name you have, %s!%n", userName);

        // Guess the user's age
        System.out.println("Let me guess your age.");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");

        // Read all remainders
        System.out.print("> ");
        int remainder3 = scanner.nextInt();
        System.out.print("> ");
        int remainder5 = scanner.nextInt();
        System.out.print("> ");
        int remainder7 = scanner.nextInt();

        // Calculate the user's age
        int age = (remainder3 * 70 + remainder5 * 21 + remainder7 * 15) % 105;

        System.out.printf("Your age is %d; that's a good time to start programming!%n", age);

        // Count to the user's chosen number
        System.out.println("Now I will prove to you that I can count to any number you want.");

        // Read a number and count to it here
        int numberToCountTo = scanner.nextInt();

        for (int i = 0; i <= numberToCountTo; i++) {
            System.out.printf("%d!%n", i);
        }

        System.out.println("Completed, have a nice day!");

        scanner.close();
    }
}
package bot;

import java.util.Scanner;

public class SimpleBot {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String botName = "Lucia";
        int botBirthYear = 2026;

        System.out.printf("Hello! My name is %s.%nI was created in %d.%n", botName, botBirthYear);

        // reading a name
        System.out.println("Please, remind me your name.");
        System.out.print("> ");
        String userName = scanner.nextLine();
        System.out.printf("What a great name you have, %s!%n", userName);
    }
}

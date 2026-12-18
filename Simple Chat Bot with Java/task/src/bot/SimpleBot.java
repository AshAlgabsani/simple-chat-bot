package bot;

import java.util.Scanner;

public class SimpleBot {
    final static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        greet("Lucia", "2026");
        remindName();
        guessAge();
        count();
        test();
        end();

        scanner.close();
    }

    static void greet(String assistantName, String birthYear) {
        System.out.printf("Hello! My name is %s.%nI was created in %s.%n",
                assistantName, birthYear);

        System.out.println("Please, remind me your name.");
    }

    static void remindName() {
        System.out.print("> ");
        String userName = scanner.nextLine();

        System.out.printf("What a great name you have, %s!%n", userName);
    }

    static void guessAge() {
        System.out.println("Let me guess your age.");
        System.out.println("Enter remainders of dividing your age by 3, 5 and 7.");

        System.out.print("> ");
        int remainder3 = scanner.nextInt();
        System.out.print("> ");
        int remainder5 = scanner.nextInt();
        System.out.print("> ");
        int remainder7 = scanner.nextInt();

        int age = (remainder3 * 70 + remainder5 * 21 + remainder7 * 15) % 105;

        System.out.printf("Your age is %d; that's a good time to start programming!%n", age);
    }

    static void count() {
        System.out.println("Now I will prove to you that I can count to any number you want.");

        int numberToCountTo = scanner.nextInt();

        for (int i = 0; i <= numberToCountTo; i++) {
            System.out.printf("%d!%n", i);
        }
    }

    static void test() {
        System.out.println("Let's test your programming knowledge.");

        // Write your code here
    }

    static void end() {
        System.out.println("Congratulations, have a nice day!");
    }
}
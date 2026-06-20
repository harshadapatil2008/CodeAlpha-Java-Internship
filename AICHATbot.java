//Codealpha internship java task2
import java.util.Scanner;

import java.time.LocalDateTime;
public class AIChatbot {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("      CODEALPHA AI CHATBOT");
        System.out.println("=================================");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Hello " + name + "!");
        System.out.println("Type 'bye' to exit.\n");

        while (true) {

            System.out.print(name + ": ");
            String msg = sc.nextLine().toLowerCase();

            if (msg.contains("hi") || msg.contains("hello")) {
                System.out.println("Bot: Hello " + name + "!");

            } else if (msg.contains("how are you")) {
                System.out.println("Bot: I am doing great. Thanks for asking!");

            } else if (msg.contains("java")) {
                System.out.println("Bot: Java is an object-oriented programming language.");

            } else if (msg.contains("internship")) {
                System.out.println("Bot: Internships help students gain practical experience.");

            } else if (msg.contains("time")) {
                System.out.println("Bot: Current Time -> " + LocalDateTime.now());

            } else if (msg.startsWith("add")) {

                try {
                    String[] parts = msg.split(" ");
                    int a = Integer.parseInt(parts[1]);
                    int b = Integer.parseInt(parts[2]);

                    System.out.println("Bot: Answer = " + (a + b));

                } catch (Exception e) {
                    System.out.println("Bot: Use format -> add 10 20");
                }

            } else if (msg.equals("bye")) {
                System.out.println("Bot: Goodbye " + name + "! Have a great day.");
                break;

            } else {
                System.out.println("Bot: Sorry, I don't understand that question.");
            }
        }

        sc.close();
    }
}
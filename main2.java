import java.util.Scanner;

public class Main2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== AI Chatbot ===");
        System.out.println("Type 'bye' to exit.\n");

        while (true) {

            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            if (input.equals("bye")) {
                System.out.println("Bot: Goodbye! Have a nice day.");
                break;
            }

            else if (input.contains("hello") || input.contains("hi")) {
                System.out.println("Bot: Hello! How can I help you?");
            }

            else if (input.contains("name")) {
                System.out.println("Bot: I am a Java AI Chatbot.");
            }

            else if (input.contains("how are you")) {
                System.out.println("Bot: I am fine. Thank you for asking!");
            }

            else if (input.contains("java")) {
                System.out.println("Bot: Java is a popular object-oriented programming language.");
            }

            else if (input.contains("college")) {
                System.out.println("Bot: Please contact your college administration for details.");
            }

            else if (input.contains("course")) {
                System.out.println("Bot: Our courses include Java, Python, AI, and Web Development.");
            }

            else if (input.contains("time")) {
                System.out.println("Bot: Sorry, I cannot provide real-time information yet.");
            }

            else {
                System.out.println("Bot: Sorry, I don't understand. Can you rephrase?");
            }
        }

        sc.close();
    }
}
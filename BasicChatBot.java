import java.util.Scanner;

public class BasicChatBot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String input;

        System.out.println("🤖 Basic AI Chatbot (type 'exit' to quit)");

        while(true) {
            System.out.print("You: ");
            input = sc.nextLine().toLowerCase();

            if(input.equals("exit")) {
                System.out.println("Bot: Goodbye!");
                break;
            }
            else if(input.contains("hello") || input.contains("hi")) {
                System.out.println("Bot: Hello! How can I help you?");
            }
            else if(input.contains("ai")) {
                System.out.println("Bot: AI means Artificial Intelligence.");
            }
            else {
                System.out.println("Bot: I don't understand. Try again.");
            }
        }

        sc.close();
    }
}
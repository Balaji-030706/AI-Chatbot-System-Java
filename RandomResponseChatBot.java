import java.util.Scanner;
import java.util.Random;

public class RandomResponseChatBot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String[] greetings = {
            "Hello there!",
            "Hi! Nice to meet you.",
            "Hey! How are you?"
        };

        System.out.println("🤖 Random Response Chatbot (type 'exit')");

        while(true) {
            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            if(input.equals("exit")) {
                System.out.println("Bot: See you soon!");
                break;
            }
            else if(input.contains("hello") || input.contains("hi")) {
                int index = rand.nextInt(greetings.length);
                System.out.println("Bot: " + greetings[index]);
            }
            else {
                System.out.println("Bot: Interesting! Tell me more.");
            }
        }

        sc.close();
    }
}
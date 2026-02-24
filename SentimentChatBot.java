import java.util.Scanner;

public class SentimentChatBot {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("🤖 Sentiment Chatbot (type 'exit')");

        while(true) {
            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            if(input.equals("exit")) {
                System.out.println("Bot: Take care!");
                break;
            }
            else if(input.contains("happy") || input.contains("good")) {
                System.out.println("Bot: That's wonderful to hear 😊");
            }
            else if(input.contains("sad") || input.contains("bad")) {
                System.out.println("Bot: I'm sorry to hear that. Stay strong 💪");
            }
            else {
                System.out.println("Bot: Thanks for sharing!");
            }
        }

        sc.close();
    }
}
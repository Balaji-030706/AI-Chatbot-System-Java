import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class FileSavingChatBot {
    public static void main(String[] args) throws IOException {

        Scanner sc = new Scanner(System.in);
        FileWriter writer = new FileWriter("chat_history.txt", true);

        System.out.println("🤖 Chatbot with Memory (type 'exit')");

        while(true) {
            System.out.print("You: ");
            String input = sc.nextLine().toLowerCase();

            writer.write("User: " + input + "\n");

            if(input.equals("exit")) {
                writer.write("Bot: Goodbye!\n");
                writer.close();
                System.out.println("Bot: Conversation saved. Goodbye!");
                break;
            }
            else {
                String response = "I am learning from this conversation.";
                System.out.println("Bot: " + response);
                writer.write("Bot: " + response + "\n");
            }
        }

        sc.close();
    }
}
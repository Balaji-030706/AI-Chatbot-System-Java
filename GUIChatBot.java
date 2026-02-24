import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUIChatBot {

    public static void main(String[] args) {

        JFrame frame = new JFrame("AI Chatbot");
        JTextArea chatArea = new JTextArea();
        JTextField inputField = new JTextField();
        JButton sendButton = new JButton("Send");

        chatArea.setEditable(false);
        frame.setLayout(new BorderLayout());

        frame.add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(inputField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        frame.add(panel, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> {
            String input = inputField.getText().toLowerCase();
            chatArea.append("You: " + input + "\n");

            if(input.contains("hello")) {
                chatArea.append("Bot: Hello! 👋\n");
            }
            else {
                chatArea.append("Bot: Interesting!\n");
            }

            inputField.setText("");
        });

        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
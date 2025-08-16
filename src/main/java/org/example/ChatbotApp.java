package org.example;

import java.util.Scanner;

public class ChatbotApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ChatbotService chatbotService = new ChatbotService();

        System.out.println("🤖 Welcome to AI Chatbot Support! Type 'exit' to quit.");

        while (true) {
            System.out.print("\nYou: ");
            String userInput = scanner.nextLine();

            if (userInput.equalsIgnoreCase("exit")) {
                System.out.println("📌 Exiting Chatbot. Have a great day! 😊");
                break;
            }

            String response = chatbotService.getResponse(userInput);
            System.out.println("Bot: " + response);
        }

        scanner.close();
    }
}
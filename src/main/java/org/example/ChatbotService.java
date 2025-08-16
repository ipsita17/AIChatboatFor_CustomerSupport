package org.example;

import java.util.Map;
import java.util.HashMap;

public class ChatbotService {
    private final ChatbotDAO chatbotDAO;
    private final Map<String, String> faqs;

    public ChatbotService() {
        this.chatbotDAO = new ChatbotDAO();
        this.faqs = chatbotDAO.getFAQs(); // Load FAQs into memory
    }

    // Process user query and return response
    public String getResponse(String userQuery) {
        String formattedQuery = userQuery.toLowerCase().trim();

        // Check if the query exists in the FAQ database
        if (faqs.containsKey(formattedQuery)) {
            String answer = faqs.get(formattedQuery);
            return answer;
        } else {
            // Generate a default answer for the new question
            String answer = "I'm not sure about that. Let me escalate this to human support. 😊";

            // Log unanswered query and its response (answer) to the user_queries table
            chatbotDAO.logUserQuery(userQuery, answer);

            // Insert the new question and answer into the FAQs table
            chatbotDAO.insertFAQ(formattedQuery, answer);

            return answer;
        }
    }
}
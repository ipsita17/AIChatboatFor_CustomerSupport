package org.example;

import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class ChatbotDAO {

    // Method to get FAQs from the database
    public Map<String, String> getFAQs() {
        Map<String, String> faqs = new HashMap<>();
        String query = "SELECT question, answer FROM faq";  // Table is "faq" (singular)

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String question = rs.getString("question");
                String answer = rs.getString("answer");
                faqs.put(question, answer);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return faqs;
    }

    // Method to log user query
    public void logUserQuery(String userQuery, String response) {
        String query = "INSERT INTO user_queries (user_query, response) VALUES (?, ?)"; // Insert both question and answer
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, userQuery);  // Insert the user query
            stmt.setString(2, response);   // Insert the response (answer)
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    // Method to insert new FAQ into the faqs table
    public void insertFAQ(String question, String answer) {
        String query = "INSERT INTO faq (question, answer) VALUES (?, ?)";  // Table is "faq"
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, question);
            stmt.setString(2, answer);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
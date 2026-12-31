package com.ajsd.chatbot.controller;

import com.ajsd.chatbot.model.ConversationContext;
import com.ajsd.chatbot.service.RuleBasedEngine;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class ChatbotController {

    private final RuleBasedEngine ruleBasedEngine;

    public ChatbotController(RuleBasedEngine ruleBasedEngine) {
        this.ruleBasedEngine = ruleBasedEngine;
    }


    @PostMapping("/chat")
    public ResponseEntity<Map<String, Object>> chat(
            @RequestBody Map<String, String> request,
            HttpSession session) {

        String userMessage = request.get("message");

        // Get or create conversation context
        ConversationContext context = (ConversationContext)
                session.getAttribute("conversationContext");
        if (context == null) {
            context = new ConversationContext();
            session.setAttribute("conversationContext", context);
        }

        String botResponse;
        if (messageIs(userMessage, "clear")) {
            // Reset the conversation context and the displayed history
            context.clear();
            context.addMessage("user", userMessage);
            botResponse = "Conversation has been reset.";
            context.addMessage("chatbot", botResponse);
        } else {
            // Record the user's input in the session conversation history
            context.addMessage("user", userMessage);

            // Process the message and get response
            botResponse = processChatMessage(userMessage, context);

            // Record the chatbot's response in the session conversation history
            context.addMessage("chatbot", botResponse);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("userMessage", userMessage);
        response.put("response", botResponse);
        response.put("conversation", context.getConversation());

        return ResponseEntity.ok(response);
    }

    private boolean messageIs(String message, String expected) {
        return message != null && message.trim().equalsIgnoreCase(expected);
    }

    private String processChatMessage(String message, ConversationContext context) {
        String response =  "";

        if (message.equalsIgnoreCase("start")) {
            return "Hello! How can I help you today?";
        } else if (message.equalsIgnoreCase("clear")) {
            context.clear();
            return "Conversation has been reset.";
        } else {

            /**  Set the value of the variable "response"
             *          to the value returned by the processUserInput method of the RuleBasedEngine class.
             *          The method should be called with the message and context as arguments.
             **/
            response = ruleBasedEngine.processUserInput(message, context);

            return  response;
        }

    }



}
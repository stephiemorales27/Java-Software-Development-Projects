package com.ajsd.chatbot.model;

/**
 * A single entry in the conversation panel.
 * "sender" is either "chatbot" or "user"; "text" is the message content.
 */
public class ChatMessage {

    private String sender;
    private String text;

    public ChatMessage() {
    }

    public ChatMessage(String sender, String text) {
        this.sender = sender;
        this.text = text;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

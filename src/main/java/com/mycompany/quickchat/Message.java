/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;

/**
 *
 * @author lab_services_student
 */

import org.json.JSONObject;
import java.util.Random;

public class Message {

    private String messageID;
    private String recipient;
    private String messageText;
    private String messageHash;
    private static int messageCount = 0;

    public Message(String recipient, String messageText) {
        if (messageText.length() > 250) {
            throw new IllegalArgumentException("Message must be less than 250 characters.");
        }
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageHash = generateMessageHash();
        messageCount++;
    }

    private String generateMessageID() {
        Random rand = new Random();
        long id = 1000000000L + (long) (rand.nextDouble() * 8999999999L);
        return String.valueOf(id);
    }

    private String generateMessageHash() {
        String firstTwoDigits = messageID.substring(0, 2);
        String[] words = messageText.trim().split("\\s+");
        String firstWord = words.length > 0 ? words[0] : "None";
        String lastWord = words.length > 1 ? words[words.length - 1] : firstWord;
        return (firstTwoDigits + ":" + messageCount + ":" + firstWord + lastWord).toUpperCase();
    }

    public static boolean checkRecipientCell(String recipient) {
        return recipient.startsWith("+27") && recipient.length() <= 12;
    }

    public static int returnTotalMessages() {
        return messageCount;
    }

    public static String printMessages(java.util.ArrayList<Message> messages) {
        if (messages.isEmpty()) {
            return "No messages sent.";
        }
        StringBuilder sb = new StringBuilder("Sent Messages:\n");
        for (Message m : messages) {
            sb.append(m.displayMessageDetails()).append("\n\n");
        }
        return sb.toString();
    }

    public String displayMessageDetails() {
        return "MessageID: " + messageID +
                "\nMessage Hash: " + messageHash +
                "\nRecipient: " + recipient +
                "\nMessage: " + messageText;
    }

    public JSONObject toJSON() {
        JSONObject obj = new JSONObject();
        obj.put("messageID", messageID);
        obj.put("messageHash", messageHash);
        obj.put("recipient", recipient);
        obj.put("messageText", messageText);
        return obj;
    }

    public String getMessageID() { return messageID; }
    public String getMessageHash() { return messageHash; }
    public String getMessageText() { return messageText; }
    public String getRecipient() { return recipient; }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author lab_services_student
 */
public class QuickChat {

     private static ArrayList<Message> sentMessages = new ArrayList<>();
    private static int totalMessagesSent = 0;

    public static void main(String[] args) {

        String firstName = JOptionPane.showInputDialog("Enter your first name:");
        String lastName = JOptionPane.showInputDialog("Enter your last name:");

        String username;
        while (true) {
            username = JOptionPane.showInputDialog("Enter your username:");
            if (Login.checkUserName(username)) {
                JOptionPane.showMessageDialog(null, "Username successfully created.");
                break;
            } else {
                JOptionPane.showMessageDialog(null, "Username must contain an underscore and be no more than 5 characters.");
            }
        }

        String password;
        while (true) {
            password = JOptionPane.showInputDialog("Enter your password:");
            if (Login.checkPasswordComplexity(password)) {
                JOptionPane.showMessageDialog(null, "Password successfully captured.");
                break;
            } else {
                JOptionPane.showMessageDialog(null, "Password must have at least 8 characters, a capital letter, a number, and a special character.");
            }
        }

        String phoneNumber;
        while (true) {
            phoneNumber = JOptionPane.showInputDialog("Enter your phone number (start with +27):");
            if (Login.checkPhoneNumber(phoneNumber)) {
                JOptionPane.showMessageDialog(null, "Phone number successfully added.");
                break;
            } else {
                JOptionPane.showMessageDialog(null, "Phone number must start with +27 and be 12 characters.");
            }
        }

        JOptionPane.showMessageDialog(null, Login.registerUser(firstName, lastName, username, password, phoneNumber));

        boolean isLoggedIn = Login.loginUser(
                JOptionPane.showInputDialog("Login - enter your username:"),
                JOptionPane.showInputDialog("Login - enter your password:")
        );

        JOptionPane.showMessageDialog(null, Login.returnLoginStatus(isLoggedIn, firstName, lastName));
        if (!isLoggedIn) return;

        JOptionPane.showMessageDialog(null, "Welcome to QuickChat.");

        int messageLimit = Integer.parseInt(JOptionPane.showInputDialog("How many messages would you like to send?"));

        while (true) {
            String menu = "Choose an option:\n1) Send Message\n2) Show recently sent messages\n3) Quit";
            int choice = Integer.parseInt(JOptionPane.showInputDialog(menu));

            switch (choice) {
                case 1 -> {
                    if (totalMessagesSent >= messageLimit) {
                        JOptionPane.showMessageDialog(null, "Message limit reached.");
                        break;
                    }

                    String recipient = JOptionPane.showInputDialog("Enter recipient's phone number (+ and 10 digits):");
                    while (!Message.checkRecipientCell(recipient)) {
                        recipient = JOptionPane.showInputDialog("Invalid recipient. Must start with '+27' and be max 12 characters. Try again:");
                    }

                    String text = JOptionPane.showInputDialog("Enter your message text:");
                    if (text.length() > 250) {
                        JOptionPane.showMessageDialog(null, "Please enter a message of less than 250 characters.");
                        break;
                    }

                    String[] options = {"Send", "Store", "Disregard"};
                    int action = JOptionPane.showOptionDialog(null, "Choose what to do with the message:",
                            "Message Options", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
                            null, options, options[0]);

                    if (action == 2 || action == JOptionPane.CLOSED_OPTION) {
                        JOptionPane.showMessageDialog(null, "Message disregarded.");
                        break;
                    }

                    try {
                        Message msg = new Message(recipient, text);
                        if (action == 0 || action == 1) {
                            sentMessages.add(msg);
                            totalMessagesSent++;
                            JOptionPane.showMessageDialog(null,
                                    (action == 0 ? "Message sent!" : "Message stored") + "\n" + msg.displayMessageDetails());
                        }
                    } catch (IllegalArgumentException e) {
                        JOptionPane.showMessageDialog(null, e.getMessage());
                    }
                }
                case 2 -> {
                    String result = Message.printMessages(sentMessages);
                    JOptionPane.showMessageDialog(null, result);
                }
                case 3 -> {
                    storeMessagesToJsonFile(sentMessages);
                    JOptionPane.showMessageDialog(null, "Total messages sent: " + totalMessagesSent + "\nExiting app.");
                    System.exit(0);
                }
                default -> JOptionPane.showMessageDialog(null, "Invalid option. Try again.");
            }
        }
    }

    public static void storeMessagesToJsonFile(ArrayList<Message> messages) {
        JSONArray jsonArray = new JSONArray();
        for (Message msg : messages) {
            jsonArray.put(msg.toJSON());
        }

        try (FileWriter file = new FileWriter("Messages.json")) {
            file.write(jsonArray.toString(4));  // pretty-print JSON
            file.flush();
            JOptionPane.showMessageDialog(null, "Messages saved to Messages.json");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving to file: " + e.getMessage());
        }
    }
}
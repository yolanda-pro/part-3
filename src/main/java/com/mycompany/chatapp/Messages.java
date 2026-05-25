
package com.mycompany.chatapp;



import java.util.Scanner;
import java.util.Random;
import java.io.FileWriter;
import java.io.IOException;

public class Messages {
            public static void main (String[] args){
                
            Scanner input = new Scanner (System.in);

    System.out.println("Welcome to QuickChat.");
    boolean running = true;
    int totalSent = 0;
    while (running){
    System.out.println("\nChoose an ooption");
    System.out.println("1) Send Messages");
    System.out.println("2) Show recently sent messages");
    System.out.println("3) Quit");
    
    int choice = input.nextInt();
    input.nextLine();
    switch (choice) {
    
        case 1:
            
    System.out.println("How many messages would you like to send?");
    int totalMessages = input.nextInt();
    input.nextLine();
    for (int i = 0; i < totalMessages; i++){
    System.out.println("\nMessage " + (i + 1));
    System.out.println("Enter reciepient number:");
    String recipient = input.nextLine();
    System.out.println("Enter your message:");
    String messageText = input.nextLine();
    
    if (messageText.length() > 250){
    int excess = messageText.length() - 250;
    System.out.println("Please enter a message of less than 250 characters");
}else {
        
        Random random = new Random();
        String messageID = "";
        for (int j = 0; j < 10; j++){
            messageID += random.nextInt(10);
        }
        
        String [] words = messageText.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        String messageHash = messageID.substring(0,2) + ":" + (i + 1) + ":" + firstWord + lastWord;
        messageHash = messageHash.toUpperCase();
        
        System.out.println("Message ready to send.");
                System.out.println("\nChoose an option:");
                System.out.println("1) Send Message");
                System.out.println("2) Disregard Message");
                System.out.println("3) Store Message to send later");
                
                int sendChoice = input.nextInt();
                input.nextLine();
                        switch (sendChoice){
                            
                            case 1:
                                
                                System.out.println("\nMessage successfully sent.");
                                System.out.println("Message ID: " + messageID);
                                System.out.println("Message Hash: " + messageHash);
                                System.out.println("Recipient: " + recipient);
                                System.out.println("Message: " + messageText);
                                totalSent++;
                                
                                break;
                                
                            case 2:
                                
                                System.out.println("Press 0 to delete the message.");
                                break;
                                
                            case 3:
                                
                                try {
                                    FileWriter writer = new FileWriter("storedMessage.json", true);
                                    writer.write("{\n" + "\"recipient\": \""  + recipient + "\",\n" + "\"message\": \"" + messageText + "\"\n" + "}\n");
                                    writer.close();
                                
                                System.out.println("Message successfully stored.");
                        } catch (IOException e){
                            System.out.println("An error has occured while storing the message");
                                }
                                break;
                                
                            default:
                                System.out.println("Invalid option.");
                        }
}
    }
            System.out.println("\nTotal messages sent: " + totalSent);
    break;
    
    case 2:
    
    System.out.println("Coming Soon.");
    break;
    
    case 3:
    
    running = false;
    System.out.println("Goodbye.");
    break;
    
   default:
            System.out.println("Invalid option.");
        }       
        }   
            input.close();
}
    public static String validateMessage(String messageText) {

    if (messageText.length() <= 250) {
        return "Message ready to send.";
    } else {
        int excess = messageText.length() - 250;
        return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
    }
}

public static String checkRecipientCell(String recipient) {

    if (recipient.startsWith("+27") && recipient.length() <= 13) {
        return "Cell phone number successfully captured.";
    } else {
        return "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.";
    }
}

public static boolean checkMessageID(String messageID) {

    return messageID.length() <= 10;
}

public static String sentMessage(int choice) {

    switch (choice) {

        case 1:
            return "Message successfully sent.";

        case 2:
            return "Press 0 to delete the message.";

        case 3:
            return "Message successfully stored.";

        default:
            return "Invalid option.";
    }
}

public static String createMessageHash(String messageID, int messageNumber, String messageText) {

    String[] words = messageText.split(" ");

    String firstWord = words[0];
    String lastWord = words[words.length - 1];

    return messageID.substring(0, 2) + ":" + messageNumber + ":" + firstWord.toUpperCase() + lastWord.toUpperCase();
}        
}
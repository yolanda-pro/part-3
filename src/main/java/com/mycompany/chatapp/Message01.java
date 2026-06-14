package com.mycompany.chatapp;

import java.util.Random;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
      
public class Message01 {
    
    private String sender;
    private String messageID;
    private String recipient;
    private String userMessage;
    private int messageNumber;
    private String messageHash;
    
    private static ArrayList<Message01> sentMessages = new ArrayList<>();
    private static ArrayList<Message01> storedMessages = new ArrayList();
    private static ArrayList<Message01> disregardedMessages = new ArrayList<>();
    
    private static ArrayList<String> messageIDs = new ArrayList<>();
    private static ArrayList<String> messageHashes = new ArrayList<>();
    
    private static int totalMessages = 0;
    
    public Message01(String sender, String recipient, String userMessage, int messageNumber){
        
        this.sender = sender;
        this.messageID= generateMessageID();
        this.recipient= recipient;
        this.userMessage= userMessage;
        this.messageNumber= messageNumber;
        this.messageHash= createMessageHash();
    }
    
    //Generate random 10 digit ID
    private String generateMessageID(){
        Random random= new Random();
        
        long number=
                1000000000L + 
                (long) (random.nextDouble()
                 * 9000000000L);
        
        return String.valueOf(number);
          
                 
             }
    
    //Methods 
    public String getSender(){
        return sender;
    }
    
    public String getMessageID(){
        return messageID;
        
    }
    
    public String getRecipient(){
        return recipient;
        
    }
    
    public String getUserMessage(){
        return userMessage;
        
    }
    
    public String getMessageHash(){
        return messageHash;
        
    }
    
    
    //Check Message ID
    
    public boolean checkMessageID() {
        
        return messageID.length()==10;
    }
    
    
    //Check recipient cellnumber
    public String checkRecipientCell() {
        
        if (recipient.startsWith("+27") &&  recipient.length()==12) {
            return "Cellphone number succesfully captured.";
        }else{
            return "Cellphone number incorrectly formatted.";
        }
    }
    
    //Check message length
    public String checkMessageLength(){
        
        if (userMessage.length() <=250){
            
            return "Message ready to send.";
            
        }else{
            
            int excess=
                    userMessage.length() - 250;
            
            return "Message exceeds 250 characters, please reduce the size.";
        }
    }
    //Create message hash
    public String createMessageHash(){
        
        String firstTwo=
                messageID.substring(0, 2);
        
        String[] words=
                userMessage.split(" ");
        
        String firstWord=
                words[0];
        
        String lastWord=
                words[words.length - 1];
        
        return (firstTwo
                + ":"
                + messageNumber
                + ":"
                +firstWord
                +lastWord).toUpperCase();
        
        
    }
    
    //Send message
    //Display sent messages
    //Store messages
    //Disregard
    public String sentMessage(int option) {
        
        switch (option){
            
            case 1: 
                
                sentMessages.add(this);
                totalMessages++;
        
        return "Message succesfully sent.";
        
            case 2:
                disregardedMessages.add(this);
                return "Message disregarded.";
                
            case 3:
                
                storedMessages.add(this);
                
                messageIDs.add(messageID);
                messageHashes.add(messageHash);
                
                storeMessage();
                
                return "Message successfully stored.";
                
            case 4:
                Message01.storedMessageMenu();
            
        }
        return "Stored Messages Menu Opened";
    }
    
    public static void displaySentMessages(){
        
        if(sentMessages.isEmpty())
        {
            System.out.println("No sent messages.");
            return;
        }
        
        for(Message01 msg : sentMessages)
        {
            System.out.println("-------------------------");
            System.out.println("Message ID: "
                    + msg.getMessageID());
            
            System.out.println("Hash: "
                     + msg.getMessageHash());
            
            System.out.println("Recipient: "
                     + msg.getRecipient());
            
            System.out.println("Message: "
                     + msg.getUserMessage());
        
        }
    }
    
    //Print message
    public static String printMessage(String messageID, String messageHash, String recipient, String userMessage){
        
        String output= "";
          
        for (Message01 msg : sentMessages){
            
            output +=
                    "Message ID: "
                    +msg.getMessageID()
                    +"\n";
            
            output +=
                    "Message Hash: "
                    +msg.getMessageID()
                    +"\n";
            
            output +=
                    "Recipient: "
                    +msg.getRecipient()
                    +"\n";
            
            output +=
                    "Message: "
                    +msg.getUserMessage()
                    +"\n\n";
        }
        
        return output;
    }
    
    public static void displaySendersRecipients(){
        
        for(Message01 msg : storedMessages)
        {
            System.out.println(
                    "Sender: "
                    + msg.getSender()
                    + " | Recipient: "
                    + msg.getRecipient());
        }
        
    }
    
    public static void displayLongestMessage(){
        
        if (storedMessages.isEmpty())
        { 
            System.out.println("No stored Messages.");
            return;
        }
        
        Message01 longest = storedMessages.get(0);
        
        for(Message01 msg : storedMessages)
        {
            if(msg.getUserMessage().length() >
               longest.getUserMessage().length())
            {
                longest = msg;
            }
        }
        
        System.out.println(longest.getUserMessage());
    }
    
    public static void searchByID(){
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter Message ID: ");
        String id = input.nextLine();
        
        for(Message01 msg : storedMessages)
        {
            if(msg.getMessageID().equals(id))
            {
                System.out.println(msg.getUserMessage());
                return;
            }
        }
        
        System.out.println("Message not found.");
    }
    
    public static void searchByRecipient(){
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter Recipient: ");
        String recipient = input.nextLine();
        
        for(Message01 msg : storedMessages)
        {
            if(msg.getRecipient().equalsIgnoreCase(recipient))
            {
                System.out.println(msg.getUserMessage());
            }
        }
    }
    
    public static void deleteByHash(){
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter Hash: ");
        String hash = input.nextLine();
        
        for(int i = 0; i < storedMessages.size(); i++)
        {
            if(storedMessages.get(i)
                    .getMessageHash()
                    .equals(hash))
            {
                storedMessages.remove(i);
                
                System.out.println(
                        "Message deleted successfully."
                );
                
                return;
            }
        }
        
        System.out.println("Hash not found.");
    }
    
    public static void generateReport(){
        
        if(sentMessages.isEmpty())
        {
            System.out.println("No sent messages.");
            return;
        }
        
        System.out.println("\nMESSAGE REPORT");
        
        for(Message01 msg : storedMessages)
        {
            System.out.println("------------------");
            
            System.out.println(
                    "ID: " + msg.getMessageID());
            
            System.out.println(
                    "Hash: " + msg.getMessageHash());
            
            System.out.println(
                    "Recipient: " + msg.getRecipient());
            
            System.out.println(
                    "Message: " + msg.getUserMessage());
        }
    }
    
    //Return total messages
    public static int returnTotalMessages(){
        
        
        return totalMessages;
    }
    
    //Store message in JSON
    public void storeMessage(){
        
        try{
            
            FileWriter writer=
                    new FileWriter("messages.json", true);
            
            writer.write("{\n");
            
            writer.write("\"Sender\":\""
            + sender 
            + "\",\n");
            
            writer.write("\"Recipient\":\""
            + recipient + "\",\n");
            
            writer.write("\"MessageID\":\""
            + messageID
            +"\",\n");
            
            writer.write("\"Message\":\""
            + userMessage
            +"\",\n");
            
            writer.write("\"Hash\":\""
            +messageHash
            +"\"\n");
            
            writer.close();
            
        }catch (IOException e){
            
            System.out.println("Error storing message.");
        }
    }
    
    public static void storedMessageMenu(){
        
        Scanner input = new Scanner(System.in);
        
        int choice;
        
        do{
            System.out.println("\nSTORED MESSAGES");
            System.out.println("1.Display Sender and Recipient");
            System.out.println("2. Longest Stored Message");
            System.out.println("3. Search by Message ID");
            System.out.println("4. Search by Recipient");
            System.out.println("5. Delete by Hash");
            System.out.println("6. Generate Report");
            System.out.println("0. Back");
            
            choice = input.nextInt();
            input.nextLine();
            
            switch(choice)
            {
                case 1:
                    displaySendersRecipients();
                    break;
                    
                case 2:
                    displayLongestMessage();
                    break;
                    
                case 3:
                    searchByID();
                    break;
                    
                case 4:
                    searchByRecipient();
                    break;
                    
                case 5:
                    deleteByHash();
                    break;
                    
                case 6:
                    generateReport();
                    break;
            }
        }while(choice !=0);
    }
            
    
    public static void main(String[] args) {
        
        Scanner input= new Scanner (System.in);
        
        //Welcome message
        System.out.println("Welcome to QuickChat.");
        
        //Ask number of messages
        System.out.println("How many messages would you like to enter?");
        int totalMessages= input.nextInt();
        input.nextLine();
        
        while (true){
            
            System.out.println("\n1. Send Message");
            System.out.println("2. Show recently sent messages.");
            System.out.println("3. Stored Messages");
            System.out.println("4. Quit");
            
            System.out.print("Choose option: ");
            int choice = input.nextInt();
            input.nextLine();
            
            switch (choice) {
                case 1:
                    
                    for (int i =0; i < totalMessages; i++){
                        
                        System.out.println("\nMessage "
                                + (i + 1));
                        
                        System.out.print("Enter username: ");
                        String username =
                                input.nextLine();
                        
                        System.out.print("Enter recipient: ");
                        String recipient =
                                input.nextLine();
                        
                        System.out.print("Enter message: ");
                        String text=
                                input.nextLine();
                        
                        Message01 msg=
                                new Message01(
                                        username,
                                        recipient,
                                         text,
                                          i);
                        
                        //Check recipient
                        System.out.println(
                                msg.checkRecipientCell());
                        
                        //Check message length
                        System.out.println(
                               msg.checkMessageLength());
                        
                        //Display message ID
                        System.out.println(
                               "Message ID generated: "
                                +msg.getMessageID());
                        
                        //Display Hash
                        System.out.println(
                                "Message Hash: "
                                 +msg.getMessageHash());
                        
                        //Options
                        System.out.println("\n1. Send Message");
                        System.out.println("2. Disregard Message");
                        System.out.println("3. Store Message");
                        
                        int option=
                                input.nextInt();
                        
                        input.nextLine();
                        
                        System.out.println(
                               msg.sentMessage(option));
                        
                        //Show full details when sent
                        if (option== 1){
                            
                            System.out.println(
                                    "\nFULL MESSAGE DETAILS");
                            
                            System.out.println(
                                    "Message ID: "
                                     +msg.getMessageID());
                            
                            System.out.println(
                                    "Message Hash: "
                                     +msg.getMessageHash());
                            
                            System.out.println(
                                    "Recipient: "
                                     +msg.getRecipient());
                            
                            System.out.println(
                                    "Message: "
                                     +msg.getUserMessage());
                        }
                        
                    }
                    break;
                    
                case 2:
                    
                    System.out.println("\nRECENTLY SENT MESSAGES");
                    
                    if (Message01.returnTotalMessages() ==0)
                    {
                        System.out.println("No messages have been sent.");
                    }
                    else
                    {
                        Message01.displaySentMessages();
                    }
                    break;
                    
                    
                case 3:
                    
                    System.out.println(
                            "\nOpening Stored Messages Menu");
                    Message01.storedMessageMenu();
                    
                        break;
                    
                case 4:
                    
                    System.out.println(
                            "\nTotal messages sent: "
                             + Message01.returnTotalMessages());
                    
                    System.out.println("Goodbye!");
                    
                    System.exit(0);
                    
                break;
                
            }
            
            
        
        
      
    
    }
    
   
}
}
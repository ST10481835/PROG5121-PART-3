/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.chatapp;

/**
 *
 * @author Thabiso Mashego ST10481835
 */
import java.util.*;

public class StoredMessages {
    //arrays - lecturer said no arraylist
    static String sentMessages[]=new String[100];
    static String disregardedMessages[]=new String[100];
    static String storedMessages[]=new String[100];
    static String messageHashes[]=new String[100];
    static String messageIDs[]=new String[100];
    static String recipients[] = new String[100];

    static int sentCount=0,disregardedCount=0,storedCount=0;
    static String myNumber="+27838884567";

    public static void addMessage(String msg,String recip,String flag,String hash,String id){
        if(flag.equals("Sent")){ // use.equals() not ==
            sentMessages[sentCount++]=msg;
        }else if(flag.equals("Stored")){
            storedMessages[storedCount]=msg;
            recipients[storedCount]=recip;
            messageHashes[storedCount]=hash;
            messageIDs[storedCount]=id;
            storedCount++;
        }else if(flag.equals("Disregard")){
            disregardedMessages[disregardedCount++]=msg;
        }
    }

    public static void displaySenderRecipient(){
        System.out.println("Stored messages:");
        for(int i=0;i<storedCount;i=i+1){
           System.out.println(myNumber + " -> " + recipients[i]);
           System.out.println(storedMessages[i]+"\n");
        }
    }

    public static String displayLongestMessage(){
        if(storedCount==0)return "";
        String longest=storedMessages[0];
        for(int i=0;i<storedCount;i++){
            if(storedMessages[i].length()>longest.length())longest=storedMessages[i];
        }
        System.out.println(longest);
        return longest;
    }

    public static String searchByID(String id){
        for(int i=0;i<storedCount;i++){
            if(messageIDs[i].equals(id)) return storedMessages[i];
        }
        return null;
    }

    public static ArrayList<String> searchByRecipient(String num){
        ArrayList<String> results=new ArrayList<String>();
        for(int i=0;i<storedCount;i++){
            if(recipients[i].equals(num)){ // use.equals() not ==
                results.add(storedMessages[i]);
            }
        }
        return results;
    }

    public static String deleteByHash(String hash){
        for(int i=0;i<storedCount;i++){
            if(messageHashes[i].equals(hash)){
                String temp=storedMessages[i];
                for(int j=i;j<storedCount-1;j++){
                    storedMessages[j]=storedMessages[j+1];
                    recipients[j]=recipients[j+1];
                    messageHashes[j]=messageHashes[j+1];
                    messageIDs[j]=messageIDs[j+1];
                }
                storedCount--;
                return "Message: \""+temp+"\" successfully deleted.";
            }
        }
        return "Hash not found";
    }

    public static void displayReport(){
        for(int i=0;i<storedCount;i++){
            System.out.println(messageHashes[i]);
            System.out.println(recipients[i]);
            System.out.println(storedMessages[i]);
            System.out.println("---");
        }
    }

    public static void loadTestData(){
        storedCount = 0;
        sentCount = 0;
        disregardedCount = 0;

        // For testDisplaySentMessages
        sentMessages[0] = "Did you get the cake?";
        sentMessages[1] = "It is dinner time!";
        sentCount = 2;

        // For all other tests - all use "Stored" so search/delete work
        addMessage("Did you get the cake?","+27834557896","Stored","hash1","id1");
        addMessage("Where are you? You are late! I have asked you to be on time.","+27838884567","Stored","hash2","id2");
        addMessage("Yohoooo, I am at your gate.","+27834484567","Stored","hash3","id3");
        addMessage("It is dinner time!","0838884567","Stored","hash4","0123456789"); // This matches your test
        addMessage("Ok, I am leaving without you.","+27838884567","Stored","hash5","id5");
    }

    public static void storedMessagesMenu(){
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
            System.out.println("1.Sender/Recipient\n2.Longest\n3.SearchID\n4.SearchRecip\n5.Delete\n6.Report\n7.Back");
            choice=sc.nextInt();
            if(choice==1)displaySenderRecipient();
            if(choice==2)displayLongestMessage();
            if(choice==3){
                System.out.print("ID: ");
                sc.nextLine();
                String id=sc.nextLine();
                System.out.println(searchByID(id));
            }
            if(choice==4){
                System.out.print("Num: ");
                sc.nextLine();
                String n=sc.nextLine();
                System.out.println(searchByRecipient(n));
            }
            if(choice==5){
                System.out.print("Hash: ");
                sc.nextLine();
                String h=sc.nextLine();
                System.out.println(deleteByHash(h));
            }
            if(choice==6)displayReport();
        }while(choice!=7);
    }
}
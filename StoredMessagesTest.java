/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.chatapp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;


/**
 *
 * @author Thabiso Mashego ST10481835
 */
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class StoredMessagesTest {

    @BeforeEach
    public void setUp() {
        StoredMessages.storedCount=0;
        StoredMessages.sentCount=0;
        StoredMessages.disregardedCount=0;
        StoredMessages.loadTestData();
    }

    @Test
    public void testDisplaySentMessages() {
        assertEquals("Did you get the cake?", StoredMessages.sentMessages[0]);
        assertEquals("It is dinner time!", StoredMessages.sentMessages[1]);
    }

    @Test
    public void testDisplayLongestMessage() {
        String expected = "Where are you? You are late! I have asked you to be on time.";
        assertEquals(expected, StoredMessages.displayLongestMessage());
    }
    
    @Test
    public void testSearchMessageByID() {
    assertEquals("It is dinner time!", StoredMessages.searchByID("0123456789")); // use your real ID
    }

    @Test
    public void testSearchMessagesByRecipient() {
        ArrayList<String> expected = new ArrayList<String>();
        expected.add("Where are you? You are late! I have asked you to be on time.");
        expected.add("Ok, I am leaving without you.");
        assertEquals(expected, StoredMessages.searchByRecipient("+27838884567"));
    }

    @Test
    public void testDeleteMessageByHash() {
        String expected = "Message: \"Where are you? You are late! I have asked you to be on time.\" successfully deleted.";
        assertEquals(expected, StoredMessages.deleteByHash("hash2"));
    }
}
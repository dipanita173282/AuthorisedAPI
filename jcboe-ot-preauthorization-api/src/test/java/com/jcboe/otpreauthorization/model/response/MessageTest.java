package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MessageTest {

    @Test
    void testDefaultConstructorAndSetters() {
        Message message = new Message();

        message.setMessageId(1001);
        message.setApiRef("API001");
        message.setMessageRef("REF001");
        message.setMessageText("Operation successful");
        message.setMessageType("INFO");

        assertEquals(1001, message.getMessageId());
        assertEquals("API001", message.getApiRef());
        assertEquals("REF001", message.getMessageRef());
        assertEquals("Operation successful", message.getMessageText());
        assertEquals("INFO", message.getMessageType());
    }

    @Test
    void testParameterizedConstructor() {
        Message message = new Message(1002, "API002", "REF002", "Operation failed", "ERROR");

        assertEquals(1002, message.getMessageId());
        assertEquals("API002", message.getApiRef());
        assertEquals("REF002", message.getMessageRef());
        assertEquals("Operation failed", message.getMessageText());
        assertEquals("ERROR", message.getMessageType());
    }

    @Test
    void testToString() {
        Message message = new Message(2001, "API003", "REF003", "Timeout occurred", "WARN");

        String result = message.toString();

        assertTrue(result.contains("messageId=2001"));
        assertTrue(result.contains("apiRef=API003"));
        assertTrue(result.contains("messageRef=REF003"));
        assertTrue(result.contains("messageText=Timeout occurred"));
        assertTrue(result.contains("messageType=WARN"));
    }

    @Test
    void testEqualsAndHashCode() {
        Message msg1 = new Message(1, "API", "REF", "Text", "INFO");
        Message msg2 = new Message(1, "API", "REF", "Text", "INFO");

        assertNotEquals(msg1, msg2);
    }
}

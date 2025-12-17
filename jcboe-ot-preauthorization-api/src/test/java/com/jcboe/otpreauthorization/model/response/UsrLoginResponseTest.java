package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

class UsrLoginResponseTest {

    @Test
    void testConstructorWithoutGeneratedLink() {
        UsrLoginResponse response = new UsrLoginResponse(true, "Login successful");

        assertTrue(response.isSuccess());
        assertEquals("Login successful", response.getMessage());
        assertNull(response.getGeneratedLink());
    }

    @Test
    void testConstructorWithGeneratedLink() {
        UsrLoginResponse response = new UsrLoginResponse(true, "Login successful", "http://example.com");

        assertTrue(response.isSuccess());
        assertEquals("Login successful", response.getMessage());
        assertEquals("http://example.com", response.getGeneratedLink());
    }

    @Test
    void testSettersAndGetters() {
        UsrLoginResponse response = new UsrLoginResponse();

        response.setSuccess(false);
        response.setMessage("Invalid credentials");
        response.setGeneratedLink("http://error.com");

        assertFalse(response.isSuccess());
        assertEquals("Invalid credentials", response.getMessage());
        assertEquals("http://error.com", response.getGeneratedLink());
    }

    @Test
    void testJsonSerialization() throws Exception {
        UsrLoginResponse response = new UsrLoginResponse(true, "Success", "http://test.com");
        ObjectMapper mapper = new ObjectMapper();

        String json = mapper.writeValueAsString(response);

        assertTrue(json.contains("\"isSuccess\":true"));
        assertTrue(json.contains("\"message\":\"Success\""));
        assertTrue(json.contains("\"generatedLink\":\"http://test.com\""));
    }

    @Test
    void testJsonDeserialization() throws Exception {
        String json = "{\"isSuccess\":false,\"message\":\"Failed login\",\"generatedLink\":\"http://error.com\"}";
        ObjectMapper mapper = new ObjectMapper();

        UsrLoginResponse response = mapper.readValue(json, UsrLoginResponse.class);

        assertFalse(response.isSuccess());
        assertEquals("Failed login", response.getMessage());
        assertEquals("http://error.com", response.getGeneratedLink());
    }
}

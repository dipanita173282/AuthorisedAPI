package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class EmployeeNameResponseTest {

    @Test
    void testDefaultConstructorAndSetters() {
        EmployeeNameResponse response = new EmployeeNameResponse();

        response.setSuccess(true);
        response.setMessage("Login successful");
        response.setFirstName("John");
        response.setLastName("Doe");
        response.setEmployeeIdEncrypted("EMP12345");
        response.setLocationId("LOC001");
        response.setLocation("New York");
        response.setGuide("Manager");
        response.setEmailId("john.doe@example.com");
        response.setVerified(true);
        response.setPasswordAlreadyReset(false);
        response.setAccessedOn("2025-11-06 10:00:00");

        assertTrue(response.isSuccess());
        assertEquals("Login successful", response.getMessage());
        assertEquals("John", response.getFirstName());
        assertEquals("Doe", response.getLastName());
        assertEquals("EMP12345", response.getEmployeeIdEncrypted());
        assertEquals("LOC001", response.getLocationId());
        assertEquals("New York", response.getLocation());
        assertEquals("Manager", response.getGuide());
        assertEquals("john.doe@example.com", response.getEmailId());
        assertTrue(response.isVerified());
        assertFalse(response.isPasswordAlreadyReset());
        assertEquals("2025-11-06 10:00:00", response.getAccessedOn());
    }

    @Test
    void testParameterizedConstructor1() {
        EmployeeNameResponse response = new EmployeeNameResponse(
                true,
                "Success",
                "Alice",
                "Smith",
                "EMP67890",
                "LOC002",
                "Los Angeles",
                "Supervisor",
                "alice.smith@example.com",
                true,
                false,
                "2025-11-06 11:00:00"
        );

        assertTrue(response.isSuccess());
        assertEquals("Success", response.getMessage());
        assertEquals("Alice", response.getFirstName());
        assertEquals("Smith", response.getLastName());
        assertEquals("EMP67890", response.getEmployeeIdEncrypted());
        assertEquals("LOC002", response.getLocationId());
        assertEquals("Los Angeles", response.getLocation());
        assertEquals("Supervisor", response.getGuide());
        assertEquals("alice.smith@example.com", response.getEmailId());
        assertTrue(response.isVerified());
        assertFalse(response.isPasswordAlreadyReset());
        assertEquals("2025-11-06 11:00:00", response.getAccessedOn());
    }

    @Test
    void testParameterizedConstructor2() {
        EmployeeNameResponse response = new EmployeeNameResponse(
                "Bob",
                "Brown",
                "EMP78910",
                "LOC003",
                "Chicago",
                "Team Lead",
                "bob.brown@example.com",
                false,
                true
        );

        assertEquals("Bob", response.getFirstName());
        assertEquals("Brown", response.getLastName());
        assertEquals("EMP78910", response.getEmployeeIdEncrypted());
        assertEquals("LOC003", response.getLocationId());
        assertEquals("Team Lead", response.getGuide());
        assertEquals("bob.brown@example.com", response.getEmailId());
        assertFalse(response.isVerified());
        assertTrue(response.isPasswordAlreadyReset());
        assertEquals("Chicago", response.getLocation());
    }

    @Test
    void testToStringMethod() {
        EmployeeNameResponse response = new EmployeeNameResponse();
        response.setFirstName("Jane");
        response.setLastName("Doe");
        response.setSuccess(true);
        response.setMessage("Verified");

        String result = response.toString();
        assertTrue(result.contains("Jane"));
        assertTrue(result.contains("Doe"));
        assertTrue(result.contains("Verified"));
    }
}

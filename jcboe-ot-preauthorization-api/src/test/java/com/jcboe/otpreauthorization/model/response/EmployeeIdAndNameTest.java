package com.jcboe.otpreauthorization.model.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeIdAndNameTest {

    @Test
    void testDefaultConstructorAndSetters() {
        EmployeeIdAndName employee = new EmployeeIdAndName();

        employee.setId(1L);
        employee.setEmployeeId(1001L);
        employee.setEmployeeName("John Doe");
        employee.setEmail("john.doe@example.com");
        employee.setLocationId("LOC001");
        employee.setLocation("New York");
        employee.setFirstName("John");
        employee.setMiddleName("A");
        employee.setLastName("Doe");

        assertEquals(1L, employee.getId());
        assertEquals(1001L, employee.getEmployeeId());
        assertEquals("John Doe", employee.getEmployeeName());
        assertEquals("john.doe@example.com", employee.getEmail());
        assertEquals("LOC001", employee.getLocationId());
        assertEquals("New York", employee.getLocation());
        assertEquals("John", employee.getFirstName());
        assertEquals("A", employee.getMiddleName());
        assertEquals("Doe", employee.getLastName());
    }

    @Test
    void testConstructorWithIdEmployeeIdEmployeeName() {
        EmployeeIdAndName employee = new EmployeeIdAndName(1L, 1001L, "Alice Smith");

        assertEquals(1L, employee.getId());
        assertEquals(1001L, employee.getEmployeeId());
        assertEquals("Alice Smith", employee.getEmployeeName());
        assertNull(employee.getLocation());
        assertNull(employee.getEmail());
    }

    @Test
    void testConstructorWithEmployeeIdAndEmail() {
        EmployeeIdAndName employee = new EmployeeIdAndName(1002L, "alice@example.com");

        assertEquals(1002L, employee.getEmployeeId());
        assertEquals("alice@example.com", employee.getEmail());
        assertNull(employee.getEmployeeName());
        assertEquals(0L, employee.getId());
    }

    @Test
    void testConstructorWithLocationDetails() {
        EmployeeIdAndName employee = new EmployeeIdAndName(2L, 1003L, "Bob Johnson", "LOC002", "Los Angeles");

        assertEquals(2L, employee.getId());
        assertEquals(1003L, employee.getEmployeeId());
        assertEquals("Bob Johnson", employee.getEmployeeName());
        assertEquals("LOC002", employee.getLocationId());
        assertEquals("Los Angeles", employee.getLocation());
    }

    @Test
    void testConstructorWithFullDetails() {
        EmployeeIdAndName employee = new EmployeeIdAndName(
                3L, 1004L, "Charlie Brown", "LOC003", "Chicago",
                "Charlie", "M", "Brown");

        assertEquals(3L, employee.getId());
        assertEquals(1004L, employee.getEmployeeId());
        assertEquals("Charlie Brown", employee.getEmployeeName());
        assertEquals("LOC003", employee.getLocationId());
        assertEquals("Chicago", employee.getLocation());
        assertEquals("Charlie", employee.getFirstName());
        assertEquals("M", employee.getMiddleName());
        assertEquals("Brown", employee.getLastName());
    }

    @Test
    void testToStringContainsFieldValues() {
        EmployeeIdAndName employee = new EmployeeIdAndName(
                10L, 5001L, "Eve Adams", "LOC010", "Houston",
                "Eve", "K", "Adams");
        employee.setEmail("eve@example.com");

        String result = employee.toString();

        assertTrue(result.contains("Eve"));
        assertTrue(result.contains("Adams"));
        assertTrue(result.contains("LOC010"));
        assertTrue(result.contains("Houston"));
        assertTrue(result.contains("eve@example.com"));
    }

    @Test
    void testSettersOverridePreviousValues() {
        EmployeeIdAndName employee = new EmployeeIdAndName();
        employee.setEmployeeName("Old Name");
        employee.setEmployeeName("New Name");

        assertEquals("New Name", employee.getEmployeeName());
    }
}

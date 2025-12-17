package com.jcboe.otpreauthorization.model.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeInfoTest {

    @Test
    void testDefaultConstructorAndSetters() {
        EmployeeInfo employee = new EmployeeInfo();

        employee.setEmployeeId("EMP001");
        employee.setFirstName("John");
        employee.setLastName("Doe");
        employee.setMobile("9876543210");
        employee.setLocationId("LOC001");
        employee.setAccessedOn("2025-11-06 10:00:00");

        assertEquals("EMP001", employee.getEmployeeId());
        assertEquals("John", employee.getFirstName());
        assertEquals("Doe", employee.getLastName());
        assertEquals("9876543210", employee.getMobile());
        assertEquals("LOC001", employee.getLocationId());
        assertEquals("2025-11-06 10:00:00", employee.getAccessedOn());
    }

    @Test
    void testParameterizedConstructor() {
        EmployeeInfo employee = new EmployeeInfo("EMP002", "Alice", "Smith", "LOC002", "2025-11-06 12:00:00");

        assertEquals("EMP002", employee.getEmployeeId());
        assertEquals("Alice", employee.getFirstName());
        assertEquals("Smith", employee.getLastName());
        assertEquals("LOC002", employee.getLocationId());
        assertEquals("2025-11-06 12:00:00", employee.getAccessedOn());
        assertNull(employee.getMobile());
    }

    @Test
    void testToStringContainsAllValues() {
        EmployeeInfo employee = new EmployeeInfo();
        employee.setEmployeeId("EMP123");
        employee.setFirstName("Bob");
        employee.setLastName("Marley");
        employee.setMobile("9999999999");
        employee.setLocationId("LOC010");
        employee.setAccessedOn("2025-11-06 11:00:00");

        String result = employee.toString();

        assertTrue(result.contains("EMP123"));
        assertTrue(result.contains("Bob"));
        assertTrue(result.contains("Marley"));
        assertTrue(result.contains("9999999999"));
        assertTrue(result.contains("LOC010"));
        assertTrue(result.contains("2025-11-06 11:00:00"));
    }

    @Test
    void testSettersOverridePreviousValues() {
        EmployeeInfo employee = new EmployeeInfo();
        employee.setFirstName("OldName");
        employee.setFirstName("NewName");

        assertEquals("NewName", employee.getFirstName());
    }

    @Test
    void testJsonIgnoredFields() {
        // @JsonIgnore does not affect getters/setters directly, but ensures they are ignored in JSON serialization
        // Here we just validate that the fields still store values correctly
        EmployeeInfo employee = new EmployeeInfo();
        employee.setLocationId("LOC999");
        employee.setAccessedOn("2025-11-06 09:00:00");

        assertEquals("LOC999", employee.getLocationId());
        assertEquals("2025-11-06 09:00:00", employee.getAccessedOn());
    }
}

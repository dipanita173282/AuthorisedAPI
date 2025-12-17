package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class OTEmployeeBasicDetailsTest {

    @Test
    void testParameterizedConstructor() {
        OTEmployeeBasicDetails employee = new OTEmployeeBasicDetails("John", "Doe", "New York");

        assertEquals("John", employee.getFirstName());
        assertEquals("Doe", employee.getLastName());
        assertEquals("New York", employee.getLocation());
    }

    @Test
    void testSettersAndGetters() {
        OTEmployeeBasicDetails employee = new OTEmployeeBasicDetails("Jane", "Smith", "California");

        employee.setFirstName("Alice");
        employee.setLastName("Brown");
        employee.setLocation("Texas");

        assertEquals("Alice", employee.getFirstName());
        assertEquals("Brown", employee.getLastName());
        assertEquals("Texas", employee.getLocation());
    }

    @Test
    void testToString() {
        OTEmployeeBasicDetails employee = new OTEmployeeBasicDetails("Mark", "Taylor", "Chicago");

        String result = employee.toString();

        assertTrue(result.contains("firstName=Mark"));
        assertTrue(result.contains("lastName=Taylor"));
        assertTrue(result.contains("location=Chicago"));
    }

    @Test
    void testObjectEqualityByReference() {
        OTEmployeeBasicDetails emp1 = new OTEmployeeBasicDetails("Sam", "Green", "Florida");
        OTEmployeeBasicDetails emp2 = new OTEmployeeBasicDetails("Sam", "Green", "Florida");

        // Default equals() compares references since it's not overridden
        assertNotEquals(emp1, emp2);
    }
}

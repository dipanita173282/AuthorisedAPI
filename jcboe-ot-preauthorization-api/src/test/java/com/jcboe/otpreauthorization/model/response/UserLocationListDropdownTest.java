package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UserLocationListDropdownTest {

    @Test
    void testAllArgsConstructorAndGetters() {
        UserLocationListDropdown userLocation = new UserLocationListDropdown(
                1L, "D001", "Finance", "EMP123", "John Doe",
                "LOC01", "New York", "LOC01"
        );

        assertEquals(1L, userLocation.getId());
        assertEquals("D001", userLocation.getDeptCode());
        assertEquals("Finance", userLocation.getDeptName());
        assertEquals("EMP123", userLocation.getEmployeeID());
        assertEquals("John Doe", userLocation.getEmployeeName());
        assertEquals("LOC01", userLocation.getLocationID());
        assertEquals("New York", userLocation.getLocation());
        assertEquals("LOC01", userLocation.getSelectedLocId());

        assertNotNull(userLocation.toString());
        assertTrue(userLocation.toString().contains("John Doe"));
        assertTrue(userLocation.toString().contains("Finance"));
    }

    @Test
    void testSetters() {
        UserLocationListDropdown userLocation = new UserLocationListDropdown(
                0L, null, null, null, null, null, null, null
        );

        userLocation.setId(2L);
        userLocation.setDeptCode("D002");
        userLocation.setDeptName("HR");
        userLocation.setEmployeeID("EMP456");
        userLocation.setEmployeeName("Jane Smith");
        userLocation.setLocationID("LOC02");
        userLocation.setLocation("Los Angeles");
        userLocation.setSelectedLocId("LOC02");

        assertEquals(2L, userLocation.getId());
        assertEquals("D002", userLocation.getDeptCode());
        assertEquals("HR", userLocation.getDeptName());
        assertEquals("EMP456", userLocation.getEmployeeID());
        assertEquals("Jane Smith", userLocation.getEmployeeName());
        assertEquals("LOC02", userLocation.getLocationID());
        assertEquals("Los Angeles", userLocation.getLocation());
        assertEquals("LOC02", userLocation.getSelectedLocId());
    }
}

package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class LocationTest {

    @Test
    void testDefaultConstructorAndSetters() {
        Location location = new Location();

        location.setId(1);
        location.setLocationId("LOC001");
        location.setLocationName("New York");
        location.setActive(true);
        location.setLocationType("Office");
        location.setUpdatedBy("Admin");
        location.setUpdatedOn("2025-11-06");

        assertEquals(1, location.getId());
        assertEquals("LOC001", location.getLocationId());
        assertEquals("New York", location.getLocationName());
        assertTrue(location.isActive());
        assertEquals("Office", location.getLocationType());
        assertEquals("Admin", location.getUpdatedBy());
        assertEquals("2025-11-06", location.getUpdatedOn());
    }

    @Test
    void testParameterizedConstructor() {
        Location location = new Location(
                2,
                "LOC002",
                "Chicago",
                false,
                "Warehouse",
                "User1",
                "2025-11-05"
        );

        assertEquals(2, location.getId());
        assertEquals("LOC002", location.getLocationId());
        assertEquals("Chicago", location.getLocationName());
        assertFalse(location.isActive());
        assertEquals("Warehouse", location.getLocationType());
        assertEquals("User1", location.getUpdatedBy());
        assertEquals("2025-11-05", location.getUpdatedOn());
    }

    @Test
    void testToStringContainsAllFields() {
        Location location = new Location(
                3,
                "LOC003",
                "Boston",
                true,
                "Office",
                "Editor",
                "2025-11-04"
        );

        String result = location.toString();

        assertTrue(result.contains("id=3"));
        assertTrue(result.contains("locationId=LOC003"));
        assertTrue(result.contains("location=Boston"));
        assertTrue(result.contains("active=true"));
        assertTrue(result.contains("locationType=Office"));
        assertTrue(result.contains("updatedBy=Editor"));
        assertTrue(result.contains("updatedOn=2025-11-04"));
    }
}

package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class UserDetailTest {

    @Test
    void testDefaultConstructorAndSetters() {
        UserDetail user = new UserDetail();

        user.setId(1L);
        user.setUserActivityId(2L);
        user.setEmployeeId(3L);
        user.setEmployeeFirstName("John");
        user.setEmployeeMiddleName("M");
        user.setEmployeeLastName("Doe");
        user.setEmployeeName("John M Doe");
        user.setActivityId(4L);
        user.setCreatedBy(5L);
        user.setMadeInactiveBy(6L);
        user.setActive(true);
        user.setLocationId("LOC123");
        user.setLocation("New York");
        user.setEffectiveDate("2025-01-01");
        user.setEndDate("2025-12-31");
        user.setIndicator("Active");
        user.setUserAssignable(true);
        user.setUserActLocIds("L1,L2");
        user.setUserActLocations("NY,LA");
        user.setThresholdAmount("1000");
        user.setThresholdHour("10");

        assertEquals(1L, user.getId());
        assertEquals(2L, user.getUserActivityId());
        assertEquals(3L, user.getEmployeeId());
        assertEquals("John", user.getEmployeeFirstName());
        assertEquals("M", user.getEmployeeMiddleName());
        assertEquals("Doe", user.getEmployeeLastName());
        assertEquals("John M Doe", user.getEmployeeName());
        assertEquals(4L, user.getActivityId());
        assertEquals(5L, user.getCreatedBy());
        assertEquals(6L, user.getMadeInactiveBy());
        assertTrue(user.isActive());
        assertEquals("LOC123", user.getLocationId());
        assertEquals("New York", user.getLocation());
        assertEquals("2025-01-01", user.getEffectiveDate());
        assertEquals("2025-12-31", user.getEndDate());
        assertEquals("Active", user.getIndicator());
        assertTrue(user.isUserAssignable());
        assertEquals("L1,L2", user.getUserActLocIds());
        assertEquals("NY,LA", user.getUserActLocations());
        assertEquals("1000", user.getThresholdAmount());
        assertEquals("10", user.getThresholdHour());
    }

    @Test
    void testParameterizedConstructor1() {
        UserDetail user = new UserDetail(
                1L, 2L, 3L, "John", "M", "Doe", "John M Doe",
                4L, 5L, 6L, true, "LOC123", "New York"
        );

        assertEquals(1L, user.getId());
        assertEquals(2L, user.getUserActivityId());
        assertEquals(3L, user.getEmployeeId());
        assertEquals("John", user.getEmployeeFirstName());
        assertEquals("M", user.getEmployeeMiddleName());
        assertEquals("Doe", user.getEmployeeLastName());
        assertEquals("John M Doe", user.getEmployeeName());
        assertEquals(4L, user.getActivityId());
        assertEquals(5L, user.getCreatedBy());
        assertEquals(6L, user.getMadeInactiveBy());
        assertTrue(user.isActive());
        assertEquals("LOC123", user.getLocationId());
        assertEquals("New York", user.getLocation());
    }

    @Test
    void testParameterizedConstructor2() {
        UserDetail user = new UserDetail(
                10L, 20L, 30L, "John Doe", 40L, true,
                "LOC100", "Chicago", "2025-01-01", "2025-12-31",
                false, "L1,L2", "NY,LA", "2000", "8"
        );

        assertEquals(10L, user.getId());
        assertEquals(20L, user.getUserActivityId());
        assertEquals(30L, user.getEmployeeId());
        assertEquals("John Doe", user.getEmployeeName());
        assertEquals(40L, user.getActivityId());
        assertTrue(user.isActive());
        assertEquals("LOC100", user.getLocationId());
        assertEquals("Chicago", user.getLocation());
        assertEquals("2025-01-01", user.getEffectiveDate());
        assertEquals("2025-12-31", user.getEndDate());
        assertFalse(user.isUserAssignable());
        assertEquals("L1,L2", user.getUserActLocIds());
        assertEquals("NY,LA", user.getUserActLocations());
        assertEquals("2000", user.getThresholdAmount());
        assertEquals("8", user.getThresholdHour());
    }

    @Test
    void testToStringContainsAllMainFields() {
        UserDetail user = new UserDetail(
                1L, 2L, 3L, "John", "M", "Doe", "John M Doe",
                4L, 5L, 6L, true, "LOC123", "New York"
        );

        String result = user.toString();
        assertTrue(result.contains("id=1"));
        assertTrue(result.contains("userActivityId=2"));
        assertTrue(result.contains("employeeFirstName=John"));
        assertTrue(result.contains("location=New York"));
        assertTrue(result.contains("active=true"));
    }
}

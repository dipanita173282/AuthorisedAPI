package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ExportDataOverTimePreAuthTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        ExportDataOverTimePreAuth data = new ExportDataOverTimePreAuth();

        data.setEmployeeId(1001L);
        data.setEmployeeName("John Doe");
        data.setLocationId("LOC01");
        data.setLocation("New York");
        data.setWorkDate("2025-11-10");
        data.setWorkTime("8:00");
        data.setWorkOrder("WO123");
        data.setWorkOrderType("TypeA");
        data.setComments("Test comment");
        data.setStatus("Approved");
        data.setStatusValue("1");
        data.setSubmittedByName("Manager");
        data.setSubmittedDate("2025-11-10");
        data.setApprovedByName("Director");
        data.setApprovedOn("2025-11-11");
        data.setEmpTotalWork(8.0);
        data.setLocTotalWork(40.0);
        data.setAllTotalWork(80.0);
        data.setLocationCounter(5L);
        data.setEmpTotalCounter(10L);

        assertEquals(1001L, data.getEmployeeId());
        assertEquals("John Doe", data.getEmployeeName());
        assertEquals("LOC01", data.getLocationId());
        assertEquals("New York", data.getLocation());
        assertEquals("8:00", data.getWorkTime());
        assertEquals("WO123", data.getWorkOrder());
        assertEquals("TypeA", data.getWorkOrderType());
        assertEquals("Test comment", data.getComments());
        assertEquals("Approved", data.getStatus());
        assertEquals("1", data.getStatusValue());
        assertEquals("Manager", data.getSubmittedByName());
        assertEquals("2025-11-10", data.getSubmittedDate());
        assertEquals("Director", data.getApprovedByName());
        assertEquals("2025-11-11", data.getApprovedOn());
        assertEquals(8.0, data.getEmpTotalWork());
        assertEquals(40.0, data.getLocTotalWork());
        assertEquals(80.0, data.getAllTotalWork());
        assertEquals(5L, data.getLocationCounter());
        assertEquals(10L, data.getEmpTotalCounter());

        assertNotNull(data.toString());
        assertTrue(data.toString().contains("John Doe"));
        assertTrue(data.toString().contains("LOC01"));
        assertTrue(data.toString().contains("Approved"));
    }

    @Test
    void testAllArgsConstructor() {
        ExportDataOverTimePreAuth data = new ExportDataOverTimePreAuth(
                1001L, "John Doe", "LOC01", "New York",
                "2025-11-10", "8:00", "WO123", "TypeA",
                "Test comment", "Approved", "1",
                "Manager", "2025-11-10", "Director", "2025-11-11",
                8.0, 40.0, 80.0, 5L, 10L
        );

        assertEquals(1001L, data.getEmployeeId());
        assertEquals("John Doe", data.getEmployeeName());
        assertEquals("LOC01", data.getLocationId());
        assertEquals("New York", data.getLocation());
        assertEquals("WO123", data.getWorkOrder());
        assertEquals("Approved", data.getStatus());
        assertEquals(8.0, data.getEmpTotalWork());

        assertNotNull(data.toString());
    }
}

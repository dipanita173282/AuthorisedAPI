package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class OTPreAuthorizationResponseDataTest {

    @Test
    void testFullCoverage() {

        // Constructor test
        OTPreAuthorizationResponseData data = new OTPreAuthorizationResponseData(
                1L, 101L, "EMP123", "2025-11-14", "08:00-17:00",
                "Location A", "LOC01", "Worked on project", "WO123",
                "Type1", 201L, "Manager", "2025-11-13", "Approver1",
                "Approver Name", "2025-11-14", "Submitter", "Approved", "A"
        );

        // Test all setters
        data.setId(2L);
        data.setOtPreAuthID(102L);
        data.setEmployeeID("EMP999");
        data.setWorkDate("2025-11-15");
        data.setTime("09:00-18:00");
        data.setLocation("Location B");
        data.setLocationId("LOC02");
        data.setComments("New Comment");
        data.setWorkOrder("WO999");
        data.setWoType("Type2");
        data.setAuthorisationId(202L);
        data.setSubmittedByName("NewManager");
        data.setSubmittedDate("2025-11-16");
        data.setApprovedBy("Approver2");
        data.setApprovedByName("Approver Full Name");
        data.setApprovedOn("2025-11-17");
        data.setSubmittedBy("NewSubmitter");
        data.setStatus("Pending");
        data.setStatusValue("P");

        // Validate all getters
        assertEquals(2L, data.getId());
        assertEquals(102L, data.getOtPreAuthID());
        assertEquals("EMP999", data.getEmployeeID());
        assertEquals("2025-11-15", data.getWorkDate());
        assertEquals("09:00-18:00", data.getTime());
        assertEquals("Location B", data.getLocation());
        assertEquals("LOC02", data.getLocationId());
        assertEquals("New Comment", data.getComments());
        assertEquals("WO999", data.getWorkOrder());
        assertEquals("Type2", data.getWoType());
        assertEquals(202L, data.getAuthorisationId());
        assertEquals("NewManager", data.getSubmittedByName());
        assertEquals("2025-11-16", data.getSubmittedDate());
        assertEquals("Approver2", data.getApprovedBy());
        assertEquals("Approver Full Name", data.getApprovedByName());
        assertEquals("2025-11-17", data.getApprovedOn());
        assertEquals("NewSubmitter", data.getSubmittedBy());
        assertEquals("Pending", data.getStatus());
        assertEquals("P", data.getStatusValue());

        // Test toString()
        String str = data.toString();
        assertNotNull(str);
        assertTrue(str.contains("EMP999"));
        assertTrue(str.contains("Location B"));
        assertTrue(str.contains("Pending"));
        assertTrue(str.contains("LOC02"));
        assertTrue(str.contains("WO999"));
    }
}

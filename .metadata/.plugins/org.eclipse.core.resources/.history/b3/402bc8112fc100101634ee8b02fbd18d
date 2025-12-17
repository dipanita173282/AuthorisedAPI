package com.jcboe.otpreauthorization.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class OTPreAuthPrintContentReqTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        OTPreAuthPrintContentReq request = new OTPreAuthPrintContentReq();

        request.setEmployeeId("EMP001");
        request.setLocationId("LOC01");
        request.setFromDate("2025-11-01");
        request.setToDate("2025-11-10");
        request.setStatus("Approved");
        request.setTemplateName("Template1");

        assertEquals("EMP001", request.getEmployeeId());
        assertEquals("LOC01", request.getLocationId());
        assertEquals("2025-11-01", request.getFromDate());
        assertEquals("2025-11-10", request.getToDate());
        assertEquals("Approved", request.getStatus());
        assertEquals("Template1", request.getTemplateName());

        assertNotNull(request.toString());
        assertTrue(request.toString().contains("EMP001"));
        assertTrue(request.toString().contains("LOC01"));
        assertTrue(request.toString().contains("2025-11-01"));
        assertTrue(request.toString().contains("2025-11-10"));
        assertTrue(request.toString().contains("Approved"));
        assertTrue(request.toString().contains("Template1"));
    }

    @Test
    void testAllArgsConstructor() {
        OTPreAuthPrintContentReq request = new OTPreAuthPrintContentReq(
                "EMP001", "LOC01", "2025-11-01", "2025-11-10", "Approved", "Template1");

        assertEquals("EMP001", request.getEmployeeId());
        assertEquals("LOC01", request.getLocationId());
        assertEquals("2025-11-01", request.getFromDate());
        assertEquals("2025-11-10", request.getToDate());
        assertEquals("Approved", request.getStatus());
        assertEquals("Template1", request.getTemplateName());

        assertNotNull(request.toString());
    }
}

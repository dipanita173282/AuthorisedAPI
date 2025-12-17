package com.jcboe.otpreauthorization.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PreAuthorizationRequestTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        PreAuthorizationRequest request = new PreAuthorizationRequest();

        request.setLoggedinEmpId("EMP001");
        request.setEmpId("EMP002");
        request.setLocationId("LOC01");
        request.setGetEmplist(true);
        request.setGetLocationlist(false);
        request.setLookupList(true);
        request.setPageLoad(false);
        request.setStatus("Pending");
        request.setTemplateName("Template1");

        assertEquals("EMP001", request.getLoggedinEmpId());
        assertEquals("EMP002", request.getEmpId());
        assertEquals("LOC01", request.getLocationId());
        assertTrue(request.isGetEmplist());
        assertFalse(request.isGetLocationlist());
        assertTrue(request.isLookupList());
        assertFalse(request.isPageLoad());
        assertEquals("Pending", request.getStatus());
        assertEquals("Template1", request.getTemplateName());

        String toStringValue = request.toString();
        assertNotNull(toStringValue);
        assertTrue(toStringValue.contains("EMP001"));
        assertTrue(toStringValue.contains("EMP002"));
        assertTrue(toStringValue.contains("LOC01"));
        assertTrue(toStringValue.contains("Template1"));
    }

    @Test
    void testAllArgsConstructor() {
        PreAuthorizationRequest request = new PreAuthorizationRequest(
                "EMP001", "EMP002", "LOC01", true, false, true, false, "Pending", "Template1"
        );

        assertEquals("EMP001", request.getLoggedinEmpId());
        assertEquals("EMP002", request.getEmpId());
        assertEquals("LOC01", request.getLocationId());
        assertTrue(request.isGetEmplist());
        assertFalse(request.isGetLocationlist());
        assertTrue(request.isLookupList());
        assertFalse(request.isPageLoad());
        assertEquals("Pending", request.getStatus());
        assertEquals("Template1", request.getTemplateName());

        String toStringValue = request.toString();
        assertNotNull(toStringValue);
        assertTrue(toStringValue.contains("EMP001"));
        assertTrue(toStringValue.contains("Template1"));
    }
}

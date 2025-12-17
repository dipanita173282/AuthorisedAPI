package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class PreApproveOTUpdateResponseTest {

    @Test
    void testParameterizedConstructor() {
        PreAuthorizationOTUpdateResponse response =
                new PreAuthorizationOTUpdateResponse(101L, 202L, "Approved");

        assertEquals(101L, response.getPreApprovalId());
        assertEquals(202L, response.getOtAuthorisationID());
        assertEquals("Approved", response.getStatus());
    }

    @Test
    void testSettersAndGetters() {
        PreAuthorizationOTUpdateResponse response = new PreAuthorizationOTUpdateResponse();

        response.setPreApprovalId(303L);
        response.setOtAuthorisationID(404L);
        response.setStatus("Rejected");

        assertEquals(303L, response.getPreApprovalId());
        assertEquals(404L, response.getOtAuthorisationID());
        assertEquals("Rejected", response.getStatus());
    }

    @Test
    void testToStringContainsAllFields() {
        PreAuthorizationOTUpdateResponse response =
                new PreAuthorizationOTUpdateResponse(505L, 606L, "Pending");

        String result = response.toString();

        assertTrue(result.contains("preApprovalId=505"));
        assertTrue(result.contains("otAuthorisationID=606"));
        assertTrue(result.contains("status=Pending"));
    }

    @Test
    void testDefaultConstructorCreatesObject() {
        PreAuthorizationOTUpdateResponse response = new PreAuthorizationOTUpdateResponse();
        assertNotNull(response);
    }

    @Test
    void testDifferentObjectsNotEqual() {
        PreAuthorizationOTUpdateResponse r1 = new PreAuthorizationOTUpdateResponse(1L, 2L, "Approved");
        PreAuthorizationOTUpdateResponse r2 = new PreAuthorizationOTUpdateResponse(1L, 2L, "Approved");

        // Default equals() checks reference equality
        assertNotEquals(r1, r2);
    }
}

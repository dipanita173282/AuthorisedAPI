package com.jcboe.otpreauthorization.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class OTPremultipleAuthorizationRecordTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        OTPremultipleAuthorizationRecord record = new OTPremultipleAuthorizationRecord();

        record.setSubmittedBy("John Doe");
        record.setEmail("john.doe@example.com");
        record.setSubmittedDate("2025-11-06");
        record.setEmployeeId("EMP123");
        record.setLocation("New York");
        record.setWorkDate("2025-11-05");
        record.setTime("09:00-17:00");
        record.setComments("Worked on project X");
        record.setWorkOrder("WO12345");
        record.setWoType("TypeA");
        record.setIndicator("Y");
        record.setAuthorisationId(100L);

        assertEquals("John Doe", record.getSubmittedBy());
        assertEquals("john.doe@example.com", record.getEmail());
        assertEquals("2025-11-06", record.getSubmittedDate());
        assertEquals("EMP123", record.getEmployeeId());
        assertEquals("New York", record.getLocation());
        assertEquals("2025-11-05", record.getWorkDate());
        assertEquals("09:00-17:00", record.getTime());
        assertEquals("Worked on project X", record.getComments());
        assertEquals("WO12345", record.getWorkOrder());
        assertEquals("TypeA", record.getWoType());
        assertEquals("Y", record.getIndicator());
        assertEquals(100L, record.getAuthorisationId());
    }

    @Test
    void testAllArgsConstructor() {
        OTPremultipleAuthorizationRecord record = new OTPremultipleAuthorizationRecord(
                "John Doe",
                "john.doe@example.com",
                "2025-11-06",
                "EMP123",
                "New York",
                "2025-11-05",
                "09:00-17:00",
                "Worked on project X",
                "WO12345",
                "TypeA",
                "Y",
                100L
        );

        assertEquals("John Doe", record.getSubmittedBy());
        assertEquals("john.doe@example.com", record.getEmail());
        assertEquals("2025-11-06", record.getSubmittedDate());
        assertEquals("EMP123", record.getEmployeeId());
        assertEquals("New York", record.getLocation());
        assertEquals("2025-11-05", record.getWorkDate());
        assertEquals("09:00-17:00", record.getTime());
        assertEquals("Worked on project X", record.getComments());
        assertEquals("WO12345", record.getWorkOrder());
        assertEquals("TypeA", record.getWoType());
        assertEquals("Y", record.getIndicator());
        assertEquals(100L, record.getAuthorisationId());
    }

    @Test
    void testToString() {
        OTPremultipleAuthorizationRecord record = new OTPremultipleAuthorizationRecord(
                "John Doe",
                "john.doe@example.com",
                "2025-11-06",
                "EMP123",
                "New York",
                "2025-11-05",
                "09:00-17:00",
                "Worked on project X",
                "WO12345",
                "TypeA",
                "Y",
                100L
        );

        String expected = 
                "OTPremultipleAuthorizationRecord [submittedBy=John Doe, email=john.doe@example.com, "
                + "submittedDate=2025-11-06, employeeId=EMP123, location=New York, workDate=2025-11-05, "
                + "time=09:00-17:00, comments=Worked on project X, workOrder=WO12345, woType=TypeA, "
                + "indicator=Y, authorisationId=100]";

        assertEquals(expected, record.toString());
    }
}

package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class JCBOEApplicationDTOTest {

    @Test
    void testDefaultConstructorAndSetters() {
        JCBOEApplicationDTO dto = new JCBOEApplicationDTO();

        dto.setApplicationId(1001);
        dto.setApplicationName("Overtime Portal");
        dto.setApplicationUrl("https://jcboe.org/otportal");
        dto.setApplicationAbbvr("OTPORTAL");
        dto.setApplicationLocalUrl("http://localhost:8080/otportal");

        assertEquals(1001, dto.getApplicationId());
        assertEquals("Overtime Portal", dto.getApplicationName());
        assertEquals("https://jcboe.org/otportal", dto.getApplicationUrl());
        assertEquals("OTPORTAL", dto.getApplicationAbbvr());
        assertEquals("http://localhost:8080/otportal", dto.getApplicationLocalUrl());
    }

    @Test
    void testParameterizedConstructor() {
        JCBOEApplicationDTO dto = new JCBOEApplicationDTO(
                2002,
                "Payroll System",
                "https://jcboe.org/payroll",
                "PAYROLL",
                "http://localhost:8081/payroll"
        );

        assertEquals(2002, dto.getApplicationId());
        assertEquals("Payroll System", dto.getApplicationName());
        assertEquals("https://jcboe.org/payroll", dto.getApplicationUrl());
        assertEquals("PAYROLL", dto.getApplicationAbbvr());
        assertEquals("http://localhost:8081/payroll", dto.getApplicationLocalUrl());
    }

    @Test
    void testToStringContainsAllFields() {
        JCBOEApplicationDTO dto = new JCBOEApplicationDTO(
                3003,
                "HR Portal",
                "https://jcboe.org/hr",
                "HRPORTAL",
                "http://localhost:8082/hr"
        );

        String result = dto.toString();

        assertTrue(result.contains("3003"));
        assertTrue(result.contains("HR Portal"));
        assertTrue(result.contains("https://jcboe.org/hr"));
        assertTrue(result.contains("HRPORTAL"));
        assertTrue(result.contains("http://localhost:8082/hr"));
    }
}

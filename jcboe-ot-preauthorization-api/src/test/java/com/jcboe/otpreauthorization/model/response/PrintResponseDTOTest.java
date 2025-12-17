package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PrintResponseDTOTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        PrintResponseDTO dto = new PrintResponseDTO();

        dto.setSuccess(true);
        dto.setMessage("Print completed");
        dto.setPrintContent("Sample content");

        assertTrue(dto.isSuccess());
        assertEquals("Print completed", dto.getMessage());
        assertEquals("Sample content", dto.getPrintContent());
        assertNotNull(dto.toString());
        assertTrue(dto.toString().contains("Print completed"));
        assertTrue(dto.toString().contains("Sample content"));
    }

    @Test
    void testAllArgsConstructor() {
        PrintResponseDTO dto = new PrintResponseDTO(true, "Print completed", "Sample content");

        assertTrue(dto.isSuccess());
        assertEquals("Print completed", dto.getMessage());
        assertEquals("Sample content", dto.getPrintContent());
        assertNotNull(dto.toString());
        assertTrue(dto.toString().contains("Print completed"));
        assertTrue(dto.toString().contains("Sample content"));
    }
}

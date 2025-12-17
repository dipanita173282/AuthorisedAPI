package com.jcboe.otpreauthorization.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TimeMgmtConfigTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        TimeMgmtConfig config = new TimeMgmtConfig();

        config.setConfigId(101);
        config.setConfigKey("OTPreAuthRole");
        config.setConfigValue("Admin,Manager");
        config.setActive(true);
        config.setDescription("Overtime pre-authorization roles");

        assertEquals(101, config.getConfigId());
        assertEquals("OTPreAuthRole", config.getConfigKey());
        assertEquals("Admin,Manager", config.getConfigValue());
        assertTrue(config.isActive());
        assertEquals("Overtime pre-authorization roles", config.getDescription());

        assertNotNull(config.toString());
        assertTrue(config.toString().contains("101"));
        assertTrue(config.toString().contains("OTPreAuthRole"));
        assertTrue(config.toString().contains("Admin,Manager"));
        assertTrue(config.toString().contains("true"));
        assertTrue(config.toString().contains("Overtime pre-authorization roles"));
    }

    @Test
    void testAllArgsConstructor() {
        TimeMgmtConfig config = new TimeMgmtConfig(
                101, "OTPreAuthRole", "Admin,Manager", true, "Overtime pre-authorization roles");

        assertEquals(101, config.getConfigId());
        assertEquals("OTPreAuthRole", config.getConfigKey());
        assertEquals("Admin,Manager", config.getConfigValue());
        assertTrue(config.isActive());
        assertEquals("Overtime pre-authorization roles", config.getDescription());

        assertNotNull(config.toString());
    }
}

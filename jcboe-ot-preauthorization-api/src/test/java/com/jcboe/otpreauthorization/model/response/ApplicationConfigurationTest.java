package com.jcboe.otpreauthorization.model.response;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ApplicationConfigurationTest {

    @Test
    void testDefaultConstructorAndSetters() {
        ApplicationConfiguration config = new ApplicationConfiguration();

        config.setConfigurationId(1);
        config.setConfigurationkey("maxRetries");
        config.setConfigurationValue("5");
        config.setIsactive(true);
        config.setDescription("Maximum number of retries for login");

        assertEquals(1, config.getConfigurationId());
        assertEquals("maxRetries", config.getConfigurationkey());
        assertEquals("5", config.getConfigurationValue());
        assertTrue(config.isIsactive());
        assertEquals("Maximum number of retries for login", config.getDescription());
    }

    @Test
    void testParameterizedConstructor() {
        ApplicationConfiguration config = new ApplicationConfiguration(
                101, "timeout", "30", false, "Session timeout in minutes"
        );

        assertEquals(101, config.getConfigurationId());
        assertEquals("timeout", config.getConfigurationkey());
        assertEquals("30", config.getConfigurationValue());
        assertFalse(config.isIsactive());
        assertEquals("Session timeout in minutes", config.getDescription());
    }

    @Test
    void testToStringContainsFieldValues() {
        ApplicationConfiguration config = new ApplicationConfiguration(
                202, "apiUrl", "https://example.com/api", true, "API base URL"
        );

        String result = config.toString();
        assertTrue(result.contains("202"));
        assertTrue(result.contains("apiUrl"));
        assertTrue(result.contains("https://example.com/api"));
        assertTrue(result.contains("true"));
        assertTrue(result.contains("API base URL"));
    }

    @Test
    void testSettersOverridePreviousValues() {
        ApplicationConfiguration config = new ApplicationConfiguration();
        config.setConfigurationId(10);
        config.setConfigurationkey("initialKey");
        config.setConfigurationValue("initialValue");
        config.setIsactive(false);
        config.setDescription("Initial description");

        // Modify values
        config.setConfigurationId(20);
        config.setConfigurationkey("updatedKey");
        config.setConfigurationValue("updatedValue");
        config.setIsactive(true);
        config.setDescription("Updated description");

        assertEquals(20, config.getConfigurationId());
        assertEquals("updatedKey", config.getConfigurationkey());
        assertEquals("updatedValue", config.getConfigurationValue());
        assertTrue(config.isIsactive());
        assertEquals("Updated description", config.getDescription());
    }
}

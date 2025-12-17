package com.jcboe.otpreauthorization.model.request;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class UserDetailDTOTest {

    @Test
    void testNoArgsConstructorAndSetters() {
        UserDetailDTO user = new UserDetailDTO();

        user.setUserName("john.doe");
        user.setUserPassword("pass123");
        user.setRegisteredUserID(1);
        user.setUserID(1001);
        user.setUserType("Admin");
        user.setOneTimeCode(123456);
        user.setRegisteredEmail("john.doe@example.com");
        user.setOtpSentOn("2025-11-05 10:00:00");
        user.setRegisteredOn("2025-11-01");
        user.setPasswordReset(true);
        user.setActive(true);
        user.setStatus(1);
        user.setEmployeeId(5001);
        user.setLocationId("LOC01");
        user.setFirstName("John");
        user.setMiddleName("M");
        user.setLastName("Doe");
        user.setGuide("Guide1");
        user.setEmailId("john.doe@example.com");
        user.setUpdatedBy(200);
        user.setUpdatedOn("2025-11-05");
        user.setAppRoleAbbreviation("ADM");
        user.setAppRoleName("Administrator");

        assertEquals("john.doe", user.getUserName());
        assertEquals("pass123", user.getUserPassword());
        assertEquals(1, user.getRegisteredUserID());
        assertEquals(1001, user.getUserID());
        assertEquals("Admin", user.getUserType());
        assertEquals(123456, user.getOneTimeCode());
        assertEquals("john.doe@example.com", user.getRegisteredEmail());
        assertEquals("2025-11-05 10:00:00", user.getOtpSentOn());
        assertEquals("2025-11-01", user.getRegisteredOn());
        assertTrue(user.isPasswordReset());
        assertTrue(user.isActive());
        assertEquals(1, user.getStatus());
        assertEquals(5001, user.getEmployeeId());
        assertEquals("LOC01", user.getLocationId());
        assertEquals("John", user.getFirstName());
        assertEquals("M", user.getMiddleName());
        assertEquals("Doe", user.getLastName());
        assertEquals("Guide1", user.getGuide());
        assertEquals("john.doe@example.com", user.getEmailId());
        assertEquals(200, user.getUpdatedBy());
        assertEquals("2025-11-05", user.getUpdatedOn());
        assertEquals("ADM", user.getAppRoleAbbreviation());
        assertEquals("Administrator", user.getAppRoleName());

        String expectedToString = "UserDetailDTO [registeredUserID=1, userID=1001, userType=Admin, oneTimeCode=123456, registeredEmail=john.doe@example.com, userPassword=pass123, otpSentOn=2025-11-05 10:00:00, registeredOn=2025-11-01, passwordReset=true, isActive=true, status=1, employeeId=5001, locationId=LOC01, firstName=John, lastName=Doe, guide=Guide1, emailId=john.doe@example.com, middleName=M, updatedBy=200, updatedOn=2025-11-05]";
        assertEquals(expectedToString, user.toString());
    }

    @Test
    void testAllArgsConstructor() {
        UserDetailDTO user = new UserDetailDTO(
                1, 1001, "Admin", 123456, "john.doe@example.com",
                "pass123", "2025-11-05 10:00:00", "2025-11-01",
                true, true, 1, 5001, "LOC01", "John", "Doe", "Guide1",
                "john.doe@example.com", "M", 200, "2025-11-05",
                "ADM", "Administrator"
        );

        assertEquals("john.doe@example.com", user.getRegisteredEmail());
        assertEquals(5001, user.getEmployeeId());
        assertEquals("LOC01", user.getLocationId());
        assertTrue(user.isActive());
        assertTrue(user.isPasswordReset());
        assertEquals(1, user.getStatus());
        assertEquals("Admin", user.getUserType());
        assertEquals(123456, user.getOneTimeCode());
        assertEquals("2025-11-05 10:00:00", user.getOtpSentOn());
    }

    @Test
    void testUserNamePasswordConstructor() {
        UserDetailDTO user = new UserDetailDTO("john.doe", "pass123");

        assertEquals("john.doe", user.getUserName());
        assertEquals("pass123", user.getUserPassword());
    }
}

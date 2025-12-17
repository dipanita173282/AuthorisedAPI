package com.jcboe.otpreauthorization.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import com.jcboe.otpreauthorization.exception.OTPreAuthorizationException;
import com.jcboe.otpreauthorization.model.request.OTPreAuthorizationLoginRequest;
import com.jcboe.otpreauthorization.model.request.UserLoginRequest;
import com.jcboe.otpreauthorization.model.response.CommonResponseDTO;
import com.jcboe.otpreauthorization.model.response.UsrNameResponse;
import com.jcboe.otpreauthorization.repo.LoginRepo;
import com.jcboe.otpreauthorization.utilities.Constant;
import com.jcboe.otpreauthorization.utilities.Utility;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class LoginServiceImplTest {

    @Mock
    private LoginRepo loginRepo;

    @Mock
    private Utility utility;

    @InjectMocks
    private LoginServiceImpl loginService;

    private OTPreAuthorizationLoginRequest loginRequest;
    private UserLoginRequest userLoginRequest;

    @BeforeEach
    void setUp() {
        loginRequest = new OTPreAuthorizationLoginRequest();
        userLoginRequest = new UserLoginRequest();
    }

    // -------------------- otpreauthorizationLogin Tests -------------------- //

    @Test
    void testOtpreauthorizationLogin_success() {
        List<Integer> dbResponse = Arrays.asList(1);

        when(loginRepo.getOtimepreauthorizatioLoginDBCall(any(OTPreAuthorizationLoginRequest.class)))
                .thenReturn(dbResponse);
        when(utility.printJson(any())).thenReturn("jsonString");
        when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2025-11-06");

        CommonResponseDTO response = loginService.otpreauthorizationLogin(loginRequest);

        assertTrue(response.isSuccess());
        assertEquals(Constant.getMessageMap().get(Constant.OTPA_EES), response.getMessage());
    }

    @Test
    void testOtpreauthorizationLogin_userNotExist() {
        List<Integer> dbResponse = Arrays.asList(-1);

        when(loginRepo.getOtimepreauthorizatioLoginDBCall(any(OTPreAuthorizationLoginRequest.class)))
                .thenReturn(dbResponse);
        when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2025-11-06");

        CommonResponseDTO response = loginService.otpreauthorizationLogin(loginRequest);

        assertFalse(response.isSuccess());
        assertEquals(Constant.getMessageMap().get(Constant.OTPA_UNG), response.getMessage());
    }

    @Test
    void testOtpreauthorizationLogin_otherFailure() {
        List<Integer> dbResponse = Arrays.asList(0);

        when(loginRepo.getOtimepreauthorizatioLoginDBCall(any(OTPreAuthorizationLoginRequest.class)))
                .thenReturn(dbResponse);
        when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2025-11-06");

        CommonResponseDTO response = loginService.otpreauthorizationLogin(loginRequest);

        assertFalse(response.isSuccess());
        assertEquals(Constant.getMessageMap().get(Constant.OTPA_URG), response.getMessage());
    }

    @Test
    void testOtpreauthorizationLogin_emptyList() {
        when(loginRepo.getOtimepreauthorizatioLoginDBCall(any(OTPreAuthorizationLoginRequest.class)))
                .thenReturn(Collections.emptyList());
        when(utility.responseDate(any(LocalDateTime.class))).thenReturn("2025-11-06");

        CommonResponseDTO response = loginService.otpreauthorizationLogin(loginRequest);

        assertFalse(response.isSuccess());
        assertEquals(Constant.getMessageMap().get(Constant.OTPA_EES), response.getMessage());
    }

    // -------------------- userDetailsName Tests -------------------- //

    @Test
    void testUserDetailsName_success() throws SQLException {
        UsrNameResponse dbResponse = new UsrNameResponse();
        dbResponse.setStatusCode(1);

        when(loginRepo.getUserNameDbCall(any(UserLoginRequest.class))).thenReturn(dbResponse);
        when(utility.printJson(any())).thenReturn("jsonString");

        UsrNameResponse response = loginService.userDetailsName(userLoginRequest);

        assertTrue(response.isSuccess());
        assertEquals(Constant.getMessageMap().get(Constant.OTPA_URG), response.getMessage());
    }

    @Test
    void testUserDetailsName_notFound() throws SQLException {
        UsrNameResponse dbResponse = new UsrNameResponse();
        dbResponse.setStatusCode(-1);

        when(loginRepo.getUserNameDbCall(any(UserLoginRequest.class))).thenReturn(dbResponse);
        when(utility.printJson(any())).thenReturn("jsonString");

        UsrNameResponse response = loginService.userDetailsName(userLoginRequest);

        assertFalse(response.isSuccess());
        assertEquals(Constant.getMessageMap().get(Constant.OTPA_EFN), response.getMessage());
    }

    @Test
    void testUserDetailsName_fail() throws SQLException {
        when(loginRepo.getUserNameDbCall(any(UserLoginRequest.class))).thenReturn(null);
        when(utility.printJson(any())).thenReturn("jsonString");

        UsrNameResponse response = loginService.userDetailsName(userLoginRequest);

        assertFalse(response.isSuccess());
        assertEquals(Constant.getMessageMap().get(Constant.OTPA_EFR), response.getMessage());
    }

    @Test
    void testUserDetailsName_sqlException() throws SQLException {
        when(loginRepo.getUserNameDbCall(any(UserLoginRequest.class))).thenThrow(new SQLException());

        try {
            loginService.userDetailsName(userLoginRequest);
        } catch (OTPreAuthorizationException ex) {
            assertEquals("Database error", ex.getMessage().substring(0, 14)); // Just checks beginning
        }
    }
}

package com.jcboe.otpreauthorization.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.jcboe.otpreauthorization.model.request.OTPreAuthorizationLoginRequest;
import com.jcboe.otpreauthorization.model.request.UserLoginRequest;
import com.jcboe.otpreauthorization.model.response.CommonResponseDTO;
import com.jcboe.otpreauthorization.model.response.UsrNameResponse;
import com.jcboe.otpreauthorization.service.ILoginService;
import com.jcboe.otpreauthorization.service.IMessageService;

@SpringBootTest
class OTPreAuthorizationLoginControllerTest {
	@Mock
	private ILoginService iUserLoginService;

	@Mock
	private IMessageService msgService;

	@InjectMocks
	private OTPreAuthorizationLoginController otPreAuthorizationLoginController;

	@BeforeEach
	void setUp() {
		otPreAuthorizationLoginController = new OTPreAuthorizationLoginController(iUserLoginService, msgService);
	}

	@Test
	void testOTPreAuthorizationLogin() {

		CommonResponseDTO expectedResponse = new CommonResponseDTO();
		OTPreAuthorizationLoginRequest req = new OTPreAuthorizationLoginRequest();

		when(iUserLoginService.otpreauthorizationLogin(req)).thenReturn(expectedResponse);

		ResponseEntity<CommonResponseDTO> responseEntity = otPreAuthorizationLoginController
				.getOTPreAuthorizationLogin(req);

		assertEquals(HttpStatus.OK, responseEntity.getStatusCode());
		assertNotNull(responseEntity.getBody());
		assertEquals(expectedResponse, responseEntity.getBody());

	}

	@Test
	void testOTgetOTPreAuthorizationUserDetails() {

		UsrNameResponse expectedResponse = new UsrNameResponse();
		UserLoginRequest req = new UserLoginRequest();

		when(iUserLoginService.userDetailsName(req)).thenReturn(expectedResponse);

		UsrNameResponse responseEntity = ((ILoginService) otPreAuthorizationLoginController).userDetailsName(req);

		assertEquals(HttpStatus.OK, responseEntity.getStatusCode());

	}

}

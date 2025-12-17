package com.jcboe.otpreauthorization.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class UserLoginRequestTest {

	@Test
	public void testNoArgsConstructorAndSetters() {
		UserLoginRequest request = new UserLoginRequest();

		request.setUserId("user123");
		request.setUserPassword("pass123");

		assertEquals("user123", request.getUserId());
		assertEquals("pass123", request.getUserPassword());
		assertEquals("HR", request.toString());
	}

	@Test
	public void testAllArgsConstructor() {
		UserLoginRequest request = new UserLoginRequest("user123", "pass123");

		assertEquals("user123", request.getUserId());
		assertEquals("pass123", request.getUserPassword());
	}

}

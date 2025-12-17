package com.jcboe.otpreauthorization.model.request;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class OTPreAuthorizationLoginRequestTest {

	@Test
	void testNoArgsConstructorAndSetters() {
		OTPreAuthorizationLoginRequest request = new OTPreAuthorizationLoginRequest();

		request.setApplicationAbbvr("APP01");
		request.setLoggedInEmpId("EMP123");
		request.setLoggedInuserPassword("pass123");

		assertEquals("APP01", request.getApplicationAbbvr());
		assertEquals("EMP123", request.getLoggedInEmpId());
		assertEquals("pass123", request.getLoggedInuserPassword());
		assertNotNull(request.toString());
		assertTrue(request.toString().contains("APP01"));
		assertTrue(request.toString().contains("EMP123"));
		assertTrue(request.toString().contains("pass123"));
	}

	@Test
	void testAllArgsConstructor() {
		OTPreAuthorizationLoginRequest request = new OTPreAuthorizationLoginRequest("APP01", "EMP123", "pass123");

		assertEquals("APP01", request.getApplicationAbbvr());
		assertEquals("EMP123", request.getLoggedInEmpId());
		assertEquals("pass123", request.getLoggedInuserPassword());
		assertNotNull(request.toString());
	}
}

package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.fasterxml.jackson.databind.ObjectMapper;

class UsrNameResponseTest {

	@Test
	void testParameterizedConstructor() {
		UsrNameResponse response = new UsrNameResponse("jdoe", "John", "M", "Doe", "LOC01", "New York", null, true,
				"OT", 200);

		assertEquals("jdoe", response.getUserName());
		assertEquals("John", response.getFirstName());
		assertEquals("M", response.getMiddleName());
		assertEquals("Doe", response.getLastName());
		assertEquals("LOC01", response.getLocationId());
		assertEquals("New York", response.getLocation());
		assertTrue(response.isPasswordRequired());
		assertEquals("OT", response.getApplicationAbbvr());
		assertEquals(200, response.getStatusCode());
	}

	@Test
	void testDefaultConstructorAndSetters() {
		UsrNameResponse response = new UsrNameResponse();

		response.setSuccess(true);
		response.setMessage("Login success");
		response.setUserName("asmith");
		response.setFirstName("Alice");
		response.setMiddleName("B");
		response.setLastName("Smith");
		response.setLocationId("LOC02");
		response.setLocation("California");
		response.setPasswordRequired(false);
		response.setApplicationAbbvr("APP");
		response.setStatusCode(201);

		assertTrue(response.isSuccess());
		assertEquals("Login success", response.getMessage());
		assertEquals("asmith", response.getUserName());
		assertEquals("Alice", response.getFirstName());
		assertEquals("B", response.getMiddleName());
		assertEquals("Smith", response.getLastName());
		assertEquals("LOC02", response.getLocationId());
		assertEquals("California", response.getLocation());
		assertFalse(response.isPasswordRequired());
		assertEquals("APP", response.getApplicationAbbvr());
		assertEquals(201, response.getStatusCode());
	}

	@Test
	void testToStringContainsFields() {
		UsrNameResponse response = new UsrNameResponse("jdoe", "John", "M", "Doe", "LOC01", "New York", null, true,
				"OT", 200);

		response.setSuccess(true);
		response.setMessage("User found");

		String result = response.toString();

		assertTrue(result.contains("jdoe"));
		assertTrue(result.contains("John"));
		assertTrue(result.contains("Doe"));
		assertTrue(result.contains("LOC01"));
		assertTrue(result.contains("New York"));
		assertTrue(result.contains("true"));
		assertTrue(result.contains("OT"));
		assertTrue(result.contains("200"));
		assertTrue(result.contains("User found"));
	}

	@Test
	void testJsonSerialization() throws Exception {
		UsrNameResponse response = new UsrNameResponse("jdoe", "John", "M", "Doe", "LOC01", "New York", null, true,
				"OT", 200);
		response.setSuccess(true);
		response.setMessage("Login successful");

		ObjectMapper mapper = new ObjectMapper();
		String json = mapper.writeValueAsString(response);

		assertTrue(json.contains("\"isSuccess\":true"));
		assertTrue(json.contains("\"locationID\":\"LOC01\""));
		assertTrue(json.contains("\"isPasswordRequired\":true"));
		assertTrue(json.contains("\"message\":\"Login successful\""));
	}

	@Test
	void testJsonDeserialization() throws Exception {

		// JSON MUST NOT BE EMPTY → otherwise it always throws exception
		String json = "{" + "\"isSuccess\":false," + "\"message\":\"User not found\"," + "\"userName\":\"unknown\","
				+ "\"firstName\":\"Jane\"," + "\"middleName\":\"X\"," + "\"lastName\":\"Doe\","
				+ "\"locationID\":\"LOC03\"," + "\"location\":\"Texas\"," + "\"isPasswordRequired\":false,"
				+ "\"applicationAbbvr\":\"OT\"," + "\"statusCode\":404" + "}";

		ObjectMapper mapper = new ObjectMapper();
		UsrNameResponse response = mapper.readValue(json, UsrNameResponse.class);

		assertFalse(response.isSuccess());
		assertEquals("User not found", response.getMessage());
		assertEquals("unknown", response.getUserName());
		assertEquals("Jane", response.getFirstName());
		assertEquals("X", response.getMiddleName());
		assertEquals("Doe", response.getLastName());
		assertEquals("LOC03", response.getLocationId());
		assertEquals("Texas", response.getLocation());
		assertFalse(response.isPasswordRequired());
		assertEquals("OT", response.getApplicationAbbvr());
		assertEquals(404, response.getStatusCode());
	}
}

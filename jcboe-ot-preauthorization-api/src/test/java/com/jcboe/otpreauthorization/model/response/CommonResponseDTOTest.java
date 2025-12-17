package com.jcboe.otpreauthorization.model.response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;

class CommonResponseDTOTest {

	@Test
	void testDefaultConstructorAndSetters() {
		CommonResponseDTO response = new CommonResponseDTO();

		List<String> records = Arrays.asList("Record1", "Record2");
		List<EmployeeIdAndName> employeeList = Collections.singletonList(new EmployeeIdAndName());
		List<Location> locationList = Collections
				.singletonList(new Location(0, "L001", "New York", false, null, null, null));
		List<LookUpDetails> lookupList = Collections
				.singletonList(new LookUpDetails(0, "Status", 0, "Active", null, null, 0, null, null));

		response.setSuccess(true);
		response.setMessage("Operation successful");
		response.setAccessedOn("2025-11-06 10:00:00");
		response.setRecords(records);
		response.setAllEmployeeList(employeeList);
		response.setAllLocationList(locationList);
		response.setLookupList(lookupList);
		response.setAllLookupList(lookupList);
		response.setFirstName("John");
		response.setLastName("Doe");
		response.setLocation("New York");
		response.setSelectedStatusAbbvr("APV");
		response.setTemplateName("TEMPLATE-01");

		assertTrue(response.isSuccess());
		assertEquals("Operation successful", response.getMessage());
		assertEquals("2025-11-06 10:00:00", response.getAccessedOn());
		assertEquals(records, response.getRecords());
		assertEquals(employeeList, response.getAllEmployeeList());
		assertEquals(locationList, response.getAllLocationList());
		assertEquals(lookupList, response.getAllLookupList());
		assertEquals("John", response.getFirstName());
		assertEquals("Doe", response.getLastName());
		assertEquals("New York", response.getLocation());
		assertEquals("APV", response.getSelectedStatusAbbvr());
		assertEquals("TEMPLATE-01", response.getTemplateName());
	}

	@Test
	void testParameterizedConstructor() {
		List<String> records = Arrays.asList("R1", "R2");
		List<EmployeeIdAndName> employeeList = Collections.singletonList(new EmployeeIdAndName());
		List<Location> allLocList = Collections
				.singletonList(new Location(0, "L002", "Los Angeles", false, null, null, null));
		List<LookUpDetails> lookupList = Collections
				.singletonList(new LookUpDetails(0, "Dept", 0, "HR", null, null, 0, null, null));

		CommonResponseDTO response = new CommonResponseDTO(false, "Failed", "2025-11-06 12:00:00", records,
				employeeList, allLocList, lookupList, "Alice", "Smith", "Los Angeles");

		assertFalse(response.isSuccess());
		assertEquals("Failed", response.getMessage());
		assertEquals("2025-11-06 12:00:00", response.getAccessedOn());
		assertEquals(records, response.getRecords());
		assertEquals(employeeList, response.getAllEmployeeList());
		assertEquals(allLocList, response.getAllLocationList());
		assertEquals(lookupList, response.getAllLookupList());
		assertEquals("Alice", response.getFirstName());
		assertEquals("Smith", response.getLastName());
		assertEquals("Los Angeles", response.getLocation());
	}

	@Test
	void testToStringContainsFieldValues() {
		CommonResponseDTO response = new CommonResponseDTO();
		response.setSuccess(true);
		response.setMessage("Success");
		response.setAccessedOn("2025-11-06");
		response.setFirstName("Bob");
		response.setLastName("Marley");
		response.setLocation("Miami");

		String result = response.toString();

		assertTrue(result.contains("Success"));
		assertTrue(result.contains("Bob"));
		assertTrue(result.contains("Marley"));
		assertTrue(result.contains("Miami"));
	}

	@Test
	void testSetterOverridesValues() {
		CommonResponseDTO response = new CommonResponseDTO();
		response.setMessage("Old message");
		response.setMessage("New message");

		assertEquals("New message", response.getMessage());
	}
}

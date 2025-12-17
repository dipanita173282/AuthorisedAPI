/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "isSuccess", "message", "accessedOn", "records" })
/**
 * 
 * 
 * Date: 09-nov-2025 Class: CommonResponseDTO.java Purpose:model class use for
 * various purpose
 *
 */
public class CommonResponseDTO {

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String accessedOn;
	private List<?> records;
	private List<EmployeeIdAndName> allEmployeeList;
	List<Location> allLocationList;
	List<LookUpDetails> allLookupList;
	private String firstName;
	private String lastName;
	private String location;
	private String selectedStatusAbbvr;
	private String templateName;

	public CommonResponseDTO() {
	}

	public CommonResponseDTO(boolean success, String message, String accessedOn, List<?> records,
			List<EmployeeIdAndName> allEmployeeList, List<Location> allLocationList, List<LookUpDetails> allLookupList,
			String firstName, String lastName, String location) {
		this.success = success;
		this.message = message;
		this.accessedOn = accessedOn;
		this.records = records;
		this.allEmployeeList = allEmployeeList;
		this.allLocationList = allLocationList;
		this.allLookupList = allLookupList;
		this.firstName = firstName;
		this.lastName = lastName;
		this.location = location;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAccessedOn() {
		return accessedOn;
	}

	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	public List<?> getRecords() {
		return records;
	}

	public void setRecords(List<?> records) {
		this.records = records;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<Location> getAllLocationList() {
		return allLocationList;
	}

	public void setAllLocationList(List<Location> allLocationList) {
		this.allLocationList = allLocationList;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public List<LookUpDetails> getAllLookupList() {
		return allLookupList;
	}

	public void setLookupList(List<LookUpDetails> allLookupList) {
		this.allLookupList = allLookupList;
	}

	public String getSelectedStatusAbbvr() {
		return selectedStatusAbbvr;
	}

	public void setSelectedStatusAbbvr(String selectedStatusAbbvr) {
		this.selectedStatusAbbvr = selectedStatusAbbvr;
	}

	public String getTemplateName() {
		return templateName;
	}

	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}

	public void setAllLookupList(List<LookUpDetails> allLookupList) {
		this.allLookupList = allLookupList;
	}

	public List<EmployeeIdAndName> getAllEmployeeList() {
		return allEmployeeList;
	}

	public void setAllEmployeeList(List<EmployeeIdAndName> allEmployeeList) {
		this.allEmployeeList = allEmployeeList;
	}

	@Override
	public String toString() {
		return "CommonResponseDTO [success=" + success + ", message=" + message + ", accessedOn=" + accessedOn
				+ ", records=" + records + ", allEmployeeList=" + allEmployeeList + ", allLocationList="
				+ allLocationList + ", allLookupList=" + allLookupList + ", firstName=" + firstName + ", lastName="
				+ lastName + ", location=" + location + ", selectedStatusAbbvr=" + selectedStatusAbbvr
				+ ", templateName=" + templateName + "]";
	}

}

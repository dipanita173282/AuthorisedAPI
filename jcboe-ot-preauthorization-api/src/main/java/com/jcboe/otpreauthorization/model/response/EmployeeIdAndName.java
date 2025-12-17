/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "id", "employeeId", "employeeName", "email" })
/**
 * 
 * 
 * Date: 09-Dec-2022 Class: EmployeeIdAndName.java Purpose: model class use for
 * various purpose
 *
 */
public class EmployeeIdAndName {

	private long id;
	@JsonProperty("employeeID")
	private long employeeId;
	private String employeeName;
	private String email;
	@JsonProperty("locationID")
	private String locationId;
	private String location;

	private String firstName;
	private String middleName;
	private String lastName;

	public EmployeeIdAndName() {
	}

	public EmployeeIdAndName(long id, long employeeId, String employeeName) {
		this.id = id;
		this.employeeId = employeeId;
		this.employeeName = employeeName;
	}

	public EmployeeIdAndName(long employeeId, String email) {
		this.employeeId = employeeId;
		this.email = email;
	}

	public EmployeeIdAndName(long id, long employeeId, String employeeName, String locationId, String location) {
		this.id = id;
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.locationId = locationId;
		this.location = location;
	}

	public EmployeeIdAndName(long id, long employeeId, String employeeName, String locationId, String location,
			String firstName, String middleName, String lastName) {
		this.id = id;
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.locationId = locationId;
		this.location = location;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getEmployeeId() {
		return employeeId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getLocation() {
		return location;
	}

	public void setEmployeeId(long employeeId) {
		this.employeeId = employeeId;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getMiddleName() {
		return middleName;
	}

	public void setMiddleName(String middleName) {
		this.middleName = middleName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	@Override
	public String toString() {
		return "EmployeeIdAndName [id=" + id + ", employeeId=" + employeeId + ", employeeName=" + employeeName
				+ ", email=" + email + ", locationId=" + locationId + ", location=" + location + ", firstName="
				+ firstName + ", middleName=" + middleName + ", lastName=" + lastName + "]";
	}

}

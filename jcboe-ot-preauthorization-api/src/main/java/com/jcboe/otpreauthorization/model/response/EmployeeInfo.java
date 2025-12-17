/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class EmployeeInfo implements Serializable {

	private static final long serialVersionUID = 8294959909855906981L;

	private String employeeId;
	private String firstName;
	private String lastName;
	private String mobile;

	@JsonIgnore
	private String locationId;
	
	@JsonIgnore
	private String accessedOn;

	public EmployeeInfo() {
	}

	public EmployeeInfo(String employeeId, String firstName, String lastName, String locationId, String accessedOn) {
		this.employeeId = employeeId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.locationId = locationId;
		this.accessedOn = accessedOn;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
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

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public String getAccessedOn() {
		return accessedOn;
	}

	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	@Override
	public String toString() {
		return "EmployeeInfo [employeeId=" + employeeId + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", mobile=" + mobile + ", locationId=" + locationId + ", accessedOn=" + accessedOn + "]";
	}

}

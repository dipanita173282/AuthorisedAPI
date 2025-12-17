/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UsrNameResponse {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	@JsonProperty("employeeID")
	private String employeeId;
	private String userName;
	private String firstName;
	private String middleName;
	private String lastName;
	@JsonProperty("locationID")
	private String locationId;
	private String location;
	@JsonProperty("isPasswordRequired")
	private boolean passwordRequired;
	private String applicationAbbvr;
	private long statusCode;

	public UsrNameResponse() {
	}

	public UsrNameResponse(String employeeId, String userName, String firstName, String middleName, String lastName,
			String locationId, String location, boolean isPasswordRequired, String applicationAbbvr, long statusCode) {
		this.employeeId = employeeId;
		this.userName = userName;
		this.firstName = firstName;
		this.middleName = middleName;
		this.lastName = lastName;
		this.locationId = locationId;
		this.location = location;
		this.passwordRequired = isPasswordRequired;
		this.applicationAbbvr = applicationAbbvr;
		this.statusCode = statusCode;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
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

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isPasswordRequired() {
		return passwordRequired;
	}

	public void setPasswordRequired(boolean passwordRequired) {
		this.passwordRequired = passwordRequired;
	}

	public String getApplicationAbbvr() {
		return applicationAbbvr;
	}

	public void setApplicationAbbvr(String applicationAbbvr) {
		this.applicationAbbvr = applicationAbbvr;
	}

	public long getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(long statusCode) {
		this.statusCode = statusCode;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	@Override
	public String toString() {
		return "UsrNameResponse [success=" + success + ", message=" + message + ", employeeId=" + employeeId
				+ ", userName=" + userName + ", firstName=" + firstName + ", middleName=" + middleName + ", lastName="
				+ lastName + ", locationId=" + locationId + ", location=" + location + ", passwordRequired="
				+ passwordRequired + ", applicationAbbvr=" + applicationAbbvr + ", statusCode=" + statusCode + "]";
	}

}

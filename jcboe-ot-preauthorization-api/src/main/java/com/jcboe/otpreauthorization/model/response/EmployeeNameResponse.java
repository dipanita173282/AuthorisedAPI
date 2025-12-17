/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * 
 * Date: 01-July-2023 Class: EmployeeNameResponse.java Purpose: for response the
 * employee name
 * 
 */
@JsonPropertyOrder({ "isSuccess", "message", "employeeIdEncrypted", "firstName", "lastName", "locationId", "guide",
		"emailId", "accessedOn" })
public class EmployeeNameResponse implements Serializable {

	private static final long serialVersionUID = 6438586988466069699L;
	private boolean isSuccess;
	private String message;
	private String firstName;
	private String lastName;
	private String employeeIdEncrypted;
	private String locationId;
	private String location;
	private String guide;
	private String emailId;
	private String accessedOn;
	private boolean isVerified;
	private boolean isPasswordAlreadyReset;

	public EmployeeNameResponse() {
	}

	public EmployeeNameResponse(boolean isSuccess, String message, String firstName, String lastName,
			String employeeIdEncrypted, String locationId, String location, String guide, String emailId,
			boolean isVerified, boolean isPasswordAlreadyReset, String accessedOn) {
		this.isSuccess = isSuccess;
		this.message = message;
		this.firstName = firstName;
		this.lastName = lastName;
		this.employeeIdEncrypted = employeeIdEncrypted;
		this.locationId = locationId;
		this.guide = guide;
		this.emailId = emailId;
		this.isPasswordAlreadyReset = isPasswordAlreadyReset;
		this.accessedOn = accessedOn;
		this.location = location;
		this.isVerified = isVerified;
	}

	public EmployeeNameResponse(String firstName, String lastName, String employeeIdEncrypted, String locationId,
			String location, String guide, String emailId, boolean isVerified, boolean isPasswordAlreadyReset) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.employeeIdEncrypted = employeeIdEncrypted;
		this.locationId = locationId;
		this.guide = guide;
		this.emailId = emailId;
		this.isVerified = isVerified;
		this.isPasswordAlreadyReset = isPasswordAlreadyReset;
		this.location = location;
	}

	@JsonProperty("isSuccess")
	public boolean isSuccess() {
		return isSuccess;
	}

	public void setSuccess(boolean isSuccess) {
		this.isSuccess = isSuccess;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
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

	public String getEmployeeIdEncrypted() {
		return employeeIdEncrypted;
	}

	public void setEmployeeIdEncrypted(String employeeIdEncrypted) {
		this.employeeIdEncrypted = employeeIdEncrypted;
	}

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public String getGuide() {
		return guide;
	}

	public void setGuide(String guide) {
		this.guide = guide;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getAccessedOn() {
		return accessedOn;
	}

	public void setAccessedOn(String accessedOn) {
		this.accessedOn = accessedOn;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@JsonProperty("isVerified")
	public boolean isVerified() {
		return isVerified;
	}

	public void setVerified(boolean isVerified) {
		this.isVerified = isVerified;
	}

	@JsonProperty("isPasswordAlreadyReset")
	public boolean isPasswordAlreadyReset() {
		return isPasswordAlreadyReset;
	}

	public void setPasswordAlreadyReset(boolean isPasswordAlreadyReset) {
		this.isPasswordAlreadyReset = isPasswordAlreadyReset;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	@Override
	public String toString() {
		return "EmployeeNameResponse [isSuccess=" + isSuccess + ", message=" + message + ", firstName=" + firstName
				+ ", lastName=" + lastName + ", employeeIdEncrypted=" + employeeIdEncrypted + ", locationId="
				+ locationId + ", guide=" + guide + ", emailId=" + emailId + ", accessedOn=" + accessedOn
				+ ", isVerified=" + isVerified + ", isPasswordAlreadyReset=" + isPasswordAlreadyReset + "]";
	}

}

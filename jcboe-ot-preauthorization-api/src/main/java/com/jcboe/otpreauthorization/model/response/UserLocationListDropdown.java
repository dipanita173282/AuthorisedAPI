/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public class UserLocationListDropdown {
	private long id;
	private String deptCode;
	private String deptName;
	@JsonProperty("employeeID")
	private String employeeID;
	private String employeeName;
	@JsonProperty("locationID")
	private String locationID;
	private String location;

	@JsonProperty("selectedLocID")
	private String selectedLocId;

	public UserLocationListDropdown(long id, String deptCode, String deptName, String employeeID, String employeeName,
			String locationID, String location, String selectedLocId) {
		this.id = id;
		this.deptCode = deptCode;
		this.deptName = deptName;
		this.employeeID = employeeID;
		this.employeeName = employeeName;
		this.locationID = locationID;
		this.location = location;
		this.selectedLocId = selectedLocId;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getDeptCode() {
		return deptCode;
	}

	public void setDeptCode(String deptCode) {
		this.deptCode = deptCode;
	}

	public String getDeptName() {
		return deptName;
	}

	public void setDeptName(String deptName) {
		this.deptName = deptName;
	}

	public String getEmployeeID() {
		return employeeID;
	}

	public void setEmployeeID(String employeeID) {
		this.employeeID = employeeID;
	}

	public String getEmployeeName() {
		return employeeName;
	}

	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}

	public String getLocationID() {
		return locationID;
	}

	public void setLocationID(String locationID) {
		this.locationID = locationID;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getSelectedLocId() {
		return selectedLocId;
	}

	public void setSelectedLocId(String selectedLocId) {
		this.selectedLocId = selectedLocId;
	}

	@Override
	public String toString() {
		return "UserLocationListDropdown [id=" + id + ", deptCode=" + deptCode + ", deptName=" + deptName
				+ ", employeeID=" + employeeID + ", employeeName=" + employeeName + ", locationID=" + locationID
				+ ", location=" + location + ", selectedLocId=" + selectedLocId + "]";
	}

}

/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;
import com.fasterxml.jackson.annotation.JsonProperty;

public class OTPreAuthorizationResponseData {
	private long id;
	private long otPreAuthID;
	private String employeeID;
	private String workDate;
	private String time;
	private String location;
	@JsonProperty("locationID")
	private String locationId;
	private String comments;
	private String workOrder;
	private String woType;
	@JsonProperty("authorisationID")
	private long authorisationId;
	private String submittedByName;
	private String submittedDate;
	private String approvedBy;
	private String approvedByName;
	private String approvedOn;
	private String submittedBy;
	private String status;
	private String statusValue;

	public OTPreAuthorizationResponseData( long id,long otPreAuthID, String employeeID, String workDate, String time,
			String location,String locationId, String comments, String workOrder, String woType, long authorisationId,
			String submittedByName, String submittedDate, String approvedBy, String approvedByName, String approvedOn,
			String submittedBy, String status, String statusValue) {
		this.id = id;
		this.otPreAuthID = otPreAuthID;
		this.employeeID = employeeID;
		this.workDate = workDate;
		this.time = time;
		this.location = location;
		this.locationId = locationId;
		this.comments = comments;
		this.workOrder = workOrder;
		this.woType = woType;
		this.authorisationId = authorisationId;
		this.submittedByName = submittedByName;
		this.submittedDate = submittedDate;
		this.approvedBy = approvedBy;
		this.approvedByName = approvedByName;
		this.approvedOn = approvedOn;
		this.submittedBy = submittedBy;
		this.status = status;
		this.statusValue = statusValue;
	}
	
	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}


	public long getOtPreAuthID() {
		return otPreAuthID;
	}

	public void setOtPreAuthID(long otPreAuthID) {
		this.otPreAuthID = otPreAuthID;
	}

	public String getEmployeeID() {
		return employeeID;
	}

	public void setEmployeeID(String employeeID) {
		this.employeeID = employeeID;
	}

	public String getWorkDate() {
		return workDate;
	}

	public void setWorkDate(String workDate) {
		this.workDate = workDate;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
	}

	public String getWorkOrder() {
		return workOrder;
	}

	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}

	public String getSubmittedByName() {
		return submittedByName;
	}

	public void setSubmittedByName(String submittedByName) {
		this.submittedByName = submittedByName;
	}

	public String getSubmittedDate() {
		return submittedDate;
	}

	public void setSubmittedDate(String submittedDate) {
		this.submittedDate = submittedDate;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	public String getApprovedByName() {
		return approvedByName;
	}

	public void setApprovedByName(String approvedByName) {
		this.approvedByName = approvedByName;
	}

	public String getApprovedOn() {
		return approvedOn;
	}

	public void setApprovedOn(String approvedOn) {
		this.approvedOn = approvedOn;
	}

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getStatusValue() {
		return statusValue;
	}

	public void setStatusValue(String statusValue) {
		this.statusValue = statusValue;
	}
	public long getAuthorisationId() {
		return authorisationId;
	}

	public void setAuthorisationId(long authorisationId) {
		this.authorisationId = authorisationId;
	}
	
	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public String getWoType() {
		return woType;
	}

	public void setWoType(String woType) {
		this.woType = woType;
	}


	@Override
	public String toString() {
		return "OTPreAuthorizationResponseData [id=" + id + ", otPreAuthID=" + otPreAuthID + ", employeeID="
				+ employeeID + ", workDate=" + workDate + ", time=" + time + ", location=" + location + ", locationId="
				+ locationId + ", comments=" + comments + ", workOrder=" + workOrder + ", woType=" + woType
				+ ", authorisationId=" + authorisationId + ", submittedByName=" + submittedByName + ", submittedDate="
				+ submittedDate + ", approvedBy=" + approvedBy + ", approvedByName=" + approvedByName + ", approvedOn="
				+ approvedOn + ", submittedBy=" + submittedBy + ", status=" + status + ", statusValue=" + statusValue
				+ "]";
	}

}

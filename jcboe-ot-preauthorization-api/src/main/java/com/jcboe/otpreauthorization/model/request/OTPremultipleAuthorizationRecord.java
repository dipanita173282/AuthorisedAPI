/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.request;
public class OTPremultipleAuthorizationRecord {

	private String submittedBy;
	private String email;
	private String submittedDate;
	private String employeeId;
	private String location;
	private String workDate;
	private String time;
	private String comments;
	private String workOrder;
	private String woType;
	private String indicator;
	private long authorisationId;

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSubmittedDate() {
		return submittedDate;
	}

	public void setSubmittedDate(String submittedDate) {
		this.submittedDate = submittedDate;
	}

	public String getEmployeeId() {
		return employeeId;
	}

	public void setEmployeeId(String employeeId) {
		this.employeeId = employeeId;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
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

	public String getWoType() {
		return woType;
	}

	public void setWoType(String woType) {
		this.woType = woType;
	}

	public OTPremultipleAuthorizationRecord() {
	}

	public String getIndicator() {
		return indicator;
	}

	public void setIndicator(String indicator) {
		this.indicator = indicator;
	}

	public long getAuthorisationId() {
		return authorisationId;
	}

	public void setAuthorisationId(long authorisationId) {
		this.authorisationId = authorisationId;
	}

	public OTPremultipleAuthorizationRecord(String submittedBy, String email, String submittedDate, String employeeId,
			String location, String workDate, String time, String comments, String workOrder, String woType,
			String indicator, long authorisationId) {
		this.submittedBy = submittedBy;
		this.email = email;
		this.submittedDate = submittedDate;
		this.employeeId = employeeId;
		this.location = location;
		this.workDate = workDate;
		this.time = time;
		this.comments = comments;
		this.workOrder = workOrder;
		this.woType = woType;
		this.indicator = indicator;
		this.authorisationId = authorisationId;
	}

	@Override
	public String toString() {
		return "OTPremultipleAuthorizationRecord [submittedBy=" + submittedBy + ", email=" + email + ", submittedDate="
				+ submittedDate + ", employeeId=" + employeeId + ", location=" + location + ", workDate=" + workDate
				+ ", time=" + time + ", comments=" + comments + ", workOrder=" + workOrder + ", woType=" + woType
				+ ", indicator=" + indicator + ", authorisationId=" + authorisationId + "]";
	}

}

/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

/**
 * Date: 09-Nov-2025
 * Class: ExportPostedDataLocEmpWise.java
 * Purpose: Model class for OT Pre-Authorization report download
 */
public class ExportDataOverTimePreAuth {

	private long employeeId;
	private String employeeName;
	private String locationId;
	private String location;
	private String workDate;
	private String workTime;
	private String workOrder;
	private String workOrderType;
	private String comments;
	private String status;
	private String statusValue;
	private String submittedByName;
	private String submittedDate;
	private String approvedByName;
	private String approvedOn;
	private double empTotalWork;
	private double locTotalWork;
	private double allTotalWork;
	private long locationCounter;
	private long empTotalCounter;

	public ExportDataOverTimePreAuth() {
	}

	public ExportDataOverTimePreAuth(long employeeId, String employeeName, String locationId, String location,
			String workDate, String workTime, String workOrder, String workOrderType, String comments, String status,
			String statusValue, String submittedByName, String submittedDate, String approvedByName, String approvedOn,
			double empTotalWork, double locTotalWork, double allTotalWork, long locationCounter, long empTotalCounter) {
		this.employeeId = employeeId;
		this.employeeName = employeeName;
		this.locationId = locationId;
		this.location = location;
		this.workDate = workDate;
		this.workTime = workTime;
		this.workOrder = workOrder;
		this.workOrderType = workOrderType;
		this.comments = comments;
		this.status = status;
		this.statusValue = statusValue;
		this.submittedByName = submittedByName;
		this.submittedDate = submittedDate;
		this.approvedByName = approvedByName;
		this.approvedOn = approvedOn;
		this.empTotalWork = empTotalWork;
		this.locTotalWork = locTotalWork;
		this.allTotalWork = allTotalWork;
		this.locationCounter = locationCounter;
		this.empTotalCounter = empTotalCounter;
	}

	// Getters and Setters

	public long getEmployeeId() {
		return employeeId;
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

	public String getWorkTime() {
		return workTime;
	}

	public void setWorkTime(String workTime) {
		this.workTime = workTime;
	}

	public String getWorkOrder() {
		return workOrder;
	}

	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}

	public String getWorkOrderType() {
		return workOrderType;
	}

	public void setWorkOrderType(String workOrderType) {
		this.workOrderType = workOrderType;
	}

	public String getComments() {
		return comments;
	}

	public void setComments(String comments) {
		this.comments = comments;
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

	public double getEmpTotalWork() {
		return empTotalWork;
	}

	public void setEmpTotalWork(double empTotalWork) {
		this.empTotalWork = empTotalWork;
	}

	public double getLocTotalWork() {
		return locTotalWork;
	}

	public void setLocTotalWork(double locTotalWork) {
		this.locTotalWork = locTotalWork;
	}

	public double getAllTotalWork() {
		return allTotalWork;
	}

	public void setAllTotalWork(double allTotalWork) {
		this.allTotalWork = allTotalWork;
	}

	public long getLocationCounter() {
		return locationCounter;
	}

	public void setLocationCounter(long locationCounter) {
		this.locationCounter = locationCounter;
	}

	public long getEmpTotalCounter() {
		return empTotalCounter;
	}

	public void setEmpTotalCounter(long empTotalCounter) {
		this.empTotalCounter = empTotalCounter;
	}

	@Override
	public String toString() {
		return "ExportPostedDataLocEmpWise [employeeId=" + employeeId + ", employeeName=" + employeeName
				+ ", locationId=" + locationId + ", location=" + location + ", workDate=" + workDate + ", workTime="
				+ workTime + ", workOrder=" + workOrder + ", workOrderType=" + workOrderType + ", comments=" + comments
				+ ", status=" + status + ", statusValue=" + statusValue + ", submittedByName=" + submittedByName
				+ ", submittedDate=" + submittedDate + ", approvedByName=" + approvedByName + ", approvedOn="
				+ approvedOn + ", empTotalWork=" + empTotalWork + ", locTotalWork=" + locTotalWork + ", allTotalWork="
				+ allTotalWork + ", locationCounter=" + locationCounter + ", empTotalCounter=" + empTotalCounter + "]";
	}
}

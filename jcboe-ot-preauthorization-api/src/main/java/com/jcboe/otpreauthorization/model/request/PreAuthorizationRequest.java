/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.request;
import com.fasterxml.jackson.annotation.JsonProperty;


public class PreAuthorizationRequest {
	
	private String loggedinEmpId;
	private String empId;
	private String locationId;
	private boolean isGetEmplist;
	private boolean isGetLocationlist;
	@JsonProperty("islookupList")
	private boolean lookupList;
	@JsonProperty("isPageLoad")
	private boolean pageLoad;
	private String status;
	private String templateName;

	public PreAuthorizationRequest() {

	}

	public PreAuthorizationRequest(String loggedinEmpId, String empId, String locationId, boolean isGetEmplist,
			boolean isGetLocationlist, boolean lookupList,boolean pageLoad,String status,String templateName) {

		this.loggedinEmpId = loggedinEmpId;
		this.empId = empId;
		this.locationId = locationId;
		this.isGetEmplist = isGetEmplist;
		this.isGetLocationlist = isGetLocationlist;
		this.lookupList = lookupList;
		this.pageLoad = pageLoad;
		this.status = status;
		this.templateName = templateName;
		
	}

	public String getLoggedinEmpId() {
		return loggedinEmpId;
	}

	public void setLoggedinEmpId(String loggedinEmpId) {
		this.loggedinEmpId = loggedinEmpId;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public boolean isGetEmplist() {
		return isGetEmplist;
	}

	public void setGetEmplist(boolean isGetEmplist) {
		this.isGetEmplist = isGetEmplist;
	}

	public boolean isGetLocationlist() {
		return isGetLocationlist;
	}

	public void setGetLocationlist(boolean isGetLocationlist) {
		this.isGetLocationlist = isGetLocationlist;
	}

	public boolean isLookupList() {
		return lookupList;
	}

	public void setLookupList(boolean lookupList) {
		this.lookupList = lookupList;
	}
	
	public boolean isPageLoad() {
		return pageLoad;
	}

	public void setPageLoad(boolean pageLoad) {
		this.pageLoad = pageLoad;
	}
	
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public String getTemplateName() {
		return templateName;
	}

	public void setTemplateName(String templateName) {
		this.templateName = templateName;
	}



	@Override
	public String toString() {
		return "PreAuthorizationRequest [loggedinEmpId=" + loggedinEmpId + ", empId=" + empId + ", locationId="
				+ locationId + ", isGetEmplist=" + isGetEmplist + ", isGetLocationlist=" + isGetLocationlist
				+ ", lookupList=" + lookupList + ", pageLoad=" + pageLoad + ", status=" + status + ", templateName="
				+ templateName + "]";
	}

	

}

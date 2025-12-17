/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

public class PreAuthorizationOTUpdateResponse {
	private long preApprovalId;
	private long otAuthorisationID;
	private String status;
	
	public PreAuthorizationOTUpdateResponse() {
		
	}
	
	public PreAuthorizationOTUpdateResponse(long preApprovalId,long otAuthorisationID, String status) {
		this.preApprovalId = preApprovalId;
		this.otAuthorisationID = otAuthorisationID;
		this.status = status;
	}

	public long getPreApprovalId() {
		return preApprovalId;
	}

	public void setPreApprovalId(long preApprovalId) {
		this.preApprovalId = preApprovalId;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
	public long getOtAuthorisationID() {
		return otAuthorisationID;
	}

	public void setOtAuthorisationID(long otAuthorisationID) {
		this.otAuthorisationID = otAuthorisationID;
	}


	@Override
	public String toString() {
		return "PreApproveOTUpdateResponse [preApprovalId=" + preApprovalId + ", otAuthorisationID=" + otAuthorisationID
				+ ", status=" + status + "]";
	}
	
	
	
	
}

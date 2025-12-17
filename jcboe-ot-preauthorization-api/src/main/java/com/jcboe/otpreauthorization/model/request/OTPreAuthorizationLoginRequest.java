/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;

public class OTPreAuthorizationLoginRequest {
	private String applicationAbbvr;
	@JsonProperty("loggedInEmpID")
	private String loggedInEmpId;

	@JsonProperty("loggedInUserPassword")
	private String loggedInuserPassword;

	public OTPreAuthorizationLoginRequest() {

	}

	public OTPreAuthorizationLoginRequest(String applicationAbbvr, String loggedInEmpId, String loggedInuserPassword) {
		this.applicationAbbvr = applicationAbbvr;
		this.loggedInEmpId = loggedInEmpId;
		this.loggedInuserPassword = loggedInuserPassword;
	}

	public String getApplicationAbbvr() {
		return applicationAbbvr;
	}

	public void setApplicationAbbvr(String applicationAbbvr) {
		this.applicationAbbvr = applicationAbbvr;
	}

	public String getLoggedInEmpId() {
		return loggedInEmpId;
	}

	public void setLoggedInEmpId(String loggedInEmpId) {
		this.loggedInEmpId = loggedInEmpId;
	}

	public String getLoggedInuserPassword() {
		return loggedInuserPassword;
	}

	public void setLoggedInuserPassword(String loggedInuserPassword) {
		this.loggedInuserPassword = loggedInuserPassword;
	}

	@Override
	public String toString() {
		return "OvertimepreapprovalLoginRequest [applicationAbbvr=" + applicationAbbvr + ", loggedInEmpId="
				+ loggedInEmpId + ", loggedInuserPassword=" + loggedInuserPassword + "]";
	}

}

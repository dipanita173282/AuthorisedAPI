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
 * 
 * Date: 26-May-2023 Class: UsrLoginResponse.java Purpose:UsrLoginResponse model
 *
 */

@JsonPropertyOrder({ "isSuccess", "message", "generatedLink"})
public class UsrLoginResponse implements Serializable {

	private static final long serialVersionUID = 8289031683869929130L;

	@JsonProperty("isSuccess")
	private boolean success;
	private String message;
	private String generatedLink;

	public UsrLoginResponse(boolean success, String message) {
		this.success = success;
		this.message = message;
	}
	public UsrLoginResponse(boolean success, String message, String generatedLink) {
		this.success = success;
		this.message = message;
		this.generatedLink = generatedLink;
	}

	public UsrLoginResponse() {
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public String getGeneratedLink() {
		return generatedLink;
	}

	public void setGeneratedLink(String generatedLink) {
		this.generatedLink = generatedLink;
	}

}

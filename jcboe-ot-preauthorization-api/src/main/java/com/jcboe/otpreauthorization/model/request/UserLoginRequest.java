/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.request;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 
 * 
 * Date: 26-May-2023 Class: UserLoginRequest.java Purpose:UserLoginRequest model
 *
 */

public class UserLoginRequest implements Serializable {

	private static final long serialVersionUID = 4316654602858680585L;

	@JsonProperty("userID")
	private String userId;

	private String userPassword;

	public UserLoginRequest() {
	}

	public UserLoginRequest(String userId, String userPassword) {

		this.userId = userId;
		this.userPassword = userPassword;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	@Override
	public String toString() {
		return "UserLoginRequest [userId=" + userId + ", userPassword=" + userPassword + "]";
	}

}

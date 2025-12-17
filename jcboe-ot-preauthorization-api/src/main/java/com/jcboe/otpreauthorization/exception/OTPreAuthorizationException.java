/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.exception;

/*
 * 
 * Date: 03-Dec-2022
 * Class: TimeMgmtException.java
 * Purpose: Time management exception throws from all over the application.
 *
 */
public class OTPreAuthorizationException extends RuntimeException {

	public OTPreAuthorizationException(final String errorMessage, final String errorCode) {
		super(errorMessage);
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
	}

	public OTPreAuthorizationException(final String errorMessage, final String errorCode, final Throwable throwable) {
		super(errorMessage, throwable);
		this.errorCode = errorCode;
		this.errorMessage = errorMessage;
	}

	private static final long serialVersionUID = 98798237498231L;
	private final String errorCode;
	private final String errorMessage;

	@Override
	public String toString() {
		return "TimeMgmtException [errorCode=" + errorCode + ", errorMessage=" + errorMessage + "]";
	}

}

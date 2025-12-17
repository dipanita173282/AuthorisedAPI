/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * 
 * 
 * Date: 09-Dec-2022 Class: PrintResponseDTO.java Purpose: model class use for
 * various purpose
 *
 */
@JsonPropertyOrder({ "success", "message" })
public class PrintResponseDTO {
	@JsonProperty("isSuccess")
	private boolean success;
	private String message;

	private String printContent;

	public PrintResponseDTO() {
	}

	public PrintResponseDTO(boolean success, String message, String printContent) {
		this.success = success;
		this.message = message;
		this.printContent = printContent;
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

	public void setMessage(String message) {
		this.message = message;
	}

	public String getPrintContent() {
		return printContent;
	}

	public void setPrintContent(String printContent) {
		this.printContent = printContent;
	}

	@Override
	public String toString() {
		return "PrintResponseDTO [success=" + success + ", message=" + message + ", printContent=" + printContent + "]";
	}

}

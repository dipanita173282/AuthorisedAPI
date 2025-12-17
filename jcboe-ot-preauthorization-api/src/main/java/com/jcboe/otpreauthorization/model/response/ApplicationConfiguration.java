/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

import java.io.Serializable;

/**
 * 
 * 
 * Date: 26-May-2023 Class: ApplicationConfiguration.java
 * Purpose:ApplicationConfiguration model
 *
 */

public class ApplicationConfiguration implements Serializable {

	private static final long serialVersionUID = -5521332406459558253L;

	private int configurationId;
	private String configurationkey;
	private String configurationValue;
	private boolean isactive;
	private String description;

	public ApplicationConfiguration() {
	}

	public ApplicationConfiguration(int configurationId, String configurationkey, String configurationValue,
			boolean isactive, String description) {
		this.configurationId = configurationId;
		this.configurationkey = configurationkey;
		this.configurationValue = configurationValue;
		this.isactive = isactive;
		this.description = description;
	}

	public int getConfigurationId() {
		return configurationId;
	}

	public void setConfigurationId(int configurationId) {
		this.configurationId = configurationId;
	}

	public String getConfigurationkey() {
		return configurationkey;
	}

	public void setConfigurationkey(String configurationkey) {
		this.configurationkey = configurationkey;
	}

	public String getConfigurationValue() {
		return configurationValue;
	}

	public void setConfigurationValue(String configurationValue) {
		this.configurationValue = configurationValue;
	}

	public boolean isIsactive() {
		return isactive;
	}

	public void setIsactive(boolean isactive) {
		this.isactive = isactive;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "ApplicationConfiguration [configurationId=" + configurationId + ", configurationkey=" + configurationkey
				+ ", configurationValue=" + configurationValue + ", isactive=" + isactive + ", description="
				+ description + "]";
	}

}

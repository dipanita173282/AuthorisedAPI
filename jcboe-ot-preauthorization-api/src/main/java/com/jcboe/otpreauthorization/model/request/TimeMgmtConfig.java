/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;

/**
 * 
 * 
 * Date: 10-11-2025 Class: TimeMgmtConfig.java Purpose: v
 *
 */
public class TimeMgmtConfig {

	@JsonProperty("configID")
	private int configId;
	private String configKey;
	private String configValue;
	@JsonProperty("IsActive")
	private boolean active;
	private String description;

	public TimeMgmtConfig() {
	}

	public TimeMgmtConfig(int configId, String configKey, String configValue, boolean active, String description) {
		this.configId = configId;
		this.configKey = configKey;
		this.configValue = configValue;
		this.active = active;
		this.description = description;
	}

	public int getConfigId() {
		return configId;
	}

	public void setConfigId(int configId) {
		this.configId = configId;
	}

	public String getConfigKey() {
		return configKey;
	}

	public void setConfigKey(String configKey) {
		this.configKey = configKey;
	}

	public String getConfigValue() {
		return configValue;
	}

	public void setConfigValue(String configValue) {
		this.configValue = configValue;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public String toString() {
		return "TimeMgmtConfig [configId=" + configId + ", configKey=" + configKey + ", configValue=" + configValue
				+ ", active=" + active + ", description=" + description + "]";
	}

}

/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "id", "locationID", "Location", "active", "locationType", "updatedBy", "updatedOn" })
/**
 * 
 * 
 * Date: 09-Dec-2022 Class: Location.java Purpose: model class use for various
 * purpose
 *
 */
public class Location {

	private int id;
	private String locationId;
	@JsonProperty("location")
	private String locationName;
	private boolean active;
	private String locationType;
	private String updatedBy;
	private String updatedOn;

	public Location() {
	}

	public Location(int id, String locationId, String locationName, boolean active, String locationType, String updatedBy,
			String updatedOn) {
		this.id = id;
		this.locationId = locationId;
		this.locationName = locationName;
		this.active = active;
		this.locationType = locationType;
		this.updatedBy = updatedBy;
		this.updatedOn = updatedOn;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getLocationId() {
		return locationId;
	}

	public void setLocationId(String locationId) {
		this.locationId = locationId;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}

	public String getLocationType() {
		return locationType;
	}

	public void setLocationType(String locationType) {
		this.locationType = locationType;
	}

	public String getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(String updatedBy) {
		this.updatedBy = updatedBy;
	}

	public String getUpdatedOn() {
		return updatedOn;
	}

	public void setUpdatedOn(String updatedOn) {
		this.updatedOn = updatedOn;
	}

	@Override
	public String toString() {
		return "Location [id=" + id + ", locationId=" + locationId + ", locationName=" + locationName + ", active=" + active
				+ ", locationType=" + locationType + ", updatedBy=" + updatedBy + ", updatedOn=" + updatedOn + "]";
	}

}

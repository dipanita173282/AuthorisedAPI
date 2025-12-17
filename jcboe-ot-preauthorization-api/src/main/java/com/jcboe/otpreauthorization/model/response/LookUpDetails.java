/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.response;

import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;


@JsonPropertyOrder({ "lookuptablevalueID", "lookuptype", "lookupvalueID", "lookupvalue", "lookupabbreviation",
		"lookupdescription", "applicationID" })
/**
 * 
 * 
 * Date: 09-Dec-2022 Class: LookUpDetails.java Purpose: model class use for
 * various purpose
 *
 */
public class LookUpDetails implements Serializable {

	private static final long serialVersionUID = -3382224471729996441L;
	@JsonProperty("lookuptablevalueID")
	private int lookuptablevalueId;
	private String lookuptype;
	@JsonProperty("lookupvalueID")
	private int lookupvalueid;
	private String lookupvalue;
	private String lookupabbreviation;
	private String lookupdescription;
	@JsonIgnore
	@JsonProperty("applicationID")
	private int applicationid;
	@JsonIgnore
	private String programAbbvr;

	private String activityType;

	@JsonIgnore
	private String defaultSelectItem;

	public LookUpDetails(int lookuptablevalueId, String lookuptype, int lookupvalueid, String lookupvalue,
			String lookupabbreviation, String lookupdescription, int applicationid, String activityType,
			String defaultSelectItem) {
		this.lookuptablevalueId = lookuptablevalueId;
		this.lookuptype = lookuptype;
		this.lookupvalueid = lookupvalueid;
		this.lookupvalue = lookupvalue;
		this.lookupabbreviation = lookupabbreviation;
		this.lookupdescription = lookupdescription;
		this.applicationid = applicationid;
		this.activityType = activityType;
		this.defaultSelectItem = defaultSelectItem;
	}

	public LookUpDetails() {
	}

	public int getLookuptablevalueId() {
		return lookuptablevalueId;
	}

	public void setLookuptablevalueId(int lookuptablevalueId) {
		this.lookuptablevalueId = lookuptablevalueId;
	}

	public String getLookuptype() {
		return lookuptype;
	}

	public void setLookuptype(String lookuptype) {
		this.lookuptype = lookuptype;
	}

	public int getLookupvalueid() {
		return lookupvalueid;
	}

	public void setLookupvalueid(int lookupvalueid) {
		this.lookupvalueid = lookupvalueid;
	}

	public String getLookupvalue() {
		return lookupvalue;
	}

	public void setLookupvalue(String lookupvalue) {
		this.lookupvalue = lookupvalue;
	}

	public String getLookupabbreviation() {
		return lookupabbreviation;
	}

	public void setLookupabbreviation(String lookupabbreviation) {
		this.lookupabbreviation = lookupabbreviation;
	}

	public String getLookupdescription() {
		return lookupdescription;
	}

	public void setLookupdescription(String lookupdescription) {
		this.lookupdescription = lookupdescription;
	}

	public int getApplicationid() {
		return applicationid;
	}

	public void setApplicationid(int applicationid) {
		this.applicationid = applicationid;
	}

	public String getProgramAbbvr() {
		return programAbbvr;
	}

	public void setProgramAbbvr(String programAbbvr) {
		this.programAbbvr = programAbbvr;
	}

	public String getActivityType() {
		return activityType;
	}

	public void setActivityType(String activityType) {
		this.activityType = activityType;
	}

	public String getDefaultSelectItem() {
		return defaultSelectItem;
	}

	public void setDefaultSelectItem(String defaultSelectItem) {
		this.defaultSelectItem = defaultSelectItem;
	}

	@Override
	public String toString() {
		return "LookUpDetails [lookuptablevalueId=" + lookuptablevalueId + ", lookuptype=" + lookuptype
				+ ", lookupvalueid=" + lookupvalueid + ", lookupvalue=" + lookupvalue + ", lookupabbreviation="
				+ lookupabbreviation + ", lookupdescription=" + lookupdescription + ", applicationid=" + applicationid
				+ ", programAbbvr=" + programAbbvr + ", activityType=" + activityType + ", defaultSelectItem="
				+ defaultSelectItem + "]";
	}

}

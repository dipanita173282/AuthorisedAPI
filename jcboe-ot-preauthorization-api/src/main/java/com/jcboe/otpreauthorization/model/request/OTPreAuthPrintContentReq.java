/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.request;

/**
 * Date: 08-Nov-2025
 * Class: OTPreAuthPrintContentReq.java
 * Purpose: Request parameter class for fncDownloadOTPreAuthorizationReport
 */
public class OTPreAuthPrintContentReq {

    private String employeeId;     // p_employee_id
    private String locationId;   // p_locationId
    private String fromDate;     // p_fromdate
    private String toDate;       // p_todate
    private String status;       // p_status
    private String templateName; // additional field

    public OTPreAuthPrintContentReq() {
    }

    public OTPreAuthPrintContentReq(String employeeId, String locationId, String fromDate, String toDate, String status, String templateName) {
        this.employeeId = employeeId;
        this.locationId = locationId;
        this.fromDate = fromDate;
        this.toDate = toDate;
        this.status = status;
        this.templateName = templateName;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public String getFromDate() {
        return fromDate;
    }

    public void setFromDate(String fromDate) {
        this.fromDate = fromDate;
    }

    public String getToDate() {
        return toDate;
    }

    public void setToDate(String toDate) {
        this.toDate = toDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    @Override
    public String toString() {
        return "OTPreAuthPrintContentReq [employeeId=" + employeeId 
                + ", locationId=" + locationId 
                + ", fromDate=" + fromDate 
                + ", toDate=" + toDate 
                + ", status=" + status 
                + ", templateName=" + templateName + "]";
    }
}

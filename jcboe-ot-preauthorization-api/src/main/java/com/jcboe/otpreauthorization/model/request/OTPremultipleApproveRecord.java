/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.model.request;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public class OTPremultipleApproveRecord {

    @JsonProperty("oTPremultipleApprove") 
    private List<OTPremultipleAuthorizationRecord> authorizationList;

    public OTPremultipleApproveRecord() {}

    public OTPremultipleApproveRecord(List<OTPremultipleAuthorizationRecord> authorizationList) {
        this.authorizationList = authorizationList;
    }

    public List<OTPremultipleAuthorizationRecord> getoTPremultipleApprove() {
        return authorizationList;
    }

    public void setoTPremultipleApprove(List<OTPremultipleAuthorizationRecord> authorizationList) {
        this.authorizationList = authorizationList;
    }
}

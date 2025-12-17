/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.service;

import com.jcboe.otpreauthorization.model.request.OTPremultipleApproveRecord;
import com.jcboe.otpreauthorization.model.request.PreAuthorizationRequest;
import com.jcboe.otpreauthorization.model.response.CommonResponseDTO;

public interface IOTPreAuthorizationDataService {

	CommonResponseDTO getOTPreAuthorizationData(PreAuthorizationRequest preApprovalReqest);

	CommonResponseDTO updateOTPreAuthorizationData(OTPremultipleApproveRecord preApprovalReq);

}

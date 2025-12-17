/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jcboe.otpreauthorization.model.request.OTPremultipleApproveRecord;
import com.jcboe.otpreauthorization.model.request.PreAuthorizationRequest;
import com.jcboe.otpreauthorization.model.response.CommonResponseDTO;
import com.jcboe.otpreauthorization.service.IMessageService;
import com.jcboe.otpreauthorization.service.IOTPreAuthorizationDataService;
import com.jcboe.otpreauthorization.utilities.Constant;

/*
 * 
 * Date: 04-11-2025
 * Class: OTPreAuthorizationController.java
 * Purpose: Fetch record for OTPreAuthorizationController
 *
 */
@RestController
public class OTPreAuthorizationController {

	private IOTPreAuthorizationDataService otPreAuthorizationDataService;
	private IMessageService msgService;


	@Autowired
	OTPreAuthorizationController(IOTPreAuthorizationDataService iOvertimepreapprovalDataService,IMessageService msgService) {
		this.otPreAuthorizationDataService = iOvertimepreapprovalDataService;
		this.msgService = msgService;

	}

	/*
	 * 
	 * Date: 04-11-2025 Method: GetOTPreAuthorizationData Purpose: For
	 * 
	 * 
	 */
	@PostMapping(path = "/GetOTPreAuthorizationData", consumes = "application/json", produces = "application/json")
	ResponseEntity<CommonResponseDTO> getOTPreAuthorizationData(@RequestBody PreAuthorizationRequest preApprovalReqest) {
         
		msgService.getMessage(Constant.OTPA_REF);

		CommonResponseDTO response = otPreAuthorizationDataService.getOTPreAuthorizationData(preApprovalReqest);

		return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);

	}

	@PostMapping(path = "/UpdateOTPreAuthorizationData", consumes = "application/json", produces = "application/json")
	ResponseEntity<CommonResponseDTO> updateOTPreAuthorizationData(
			@RequestBody OTPremultipleApproveRecord preApprovalReq) {
      
		msgService.getMessage(Constant.OTPA_REF);

		CommonResponseDTO response = otPreAuthorizationDataService.updateOTPreAuthorizationData(preApprovalReq);

		return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);

	}


}

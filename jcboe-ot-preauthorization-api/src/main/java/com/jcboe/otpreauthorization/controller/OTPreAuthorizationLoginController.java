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

import com.jcboe.otpreauthorization.model.request.OTPreAuthorizationLoginRequest;
import com.jcboe.otpreauthorization.model.request.UserLoginRequest;
import com.jcboe.otpreauthorization.model.response.CommonResponseDTO;
import com.jcboe.otpreauthorization.model.response.UsrNameResponse;
import com.jcboe.otpreauthorization.service.ILoginService;
import com.jcboe.otpreauthorization.service.IMessageService;
import com.jcboe.otpreauthorization.utilities.Constant;

/*
 * 
 * Date: 25-May-2023
 * Class: TimeSheetEntryController.java
 * Purpose: time management entry application Manage TimeSheetLogin, LoginLinkVerification,
 *  SubmittedTimeSheetEntry API's are used in this class
 *
 */

@RestController
public class OTPreAuthorizationLoginController {

	private ILoginService loginService;
	private IMessageService iMessageService;

	@Autowired
	public OTPreAuthorizationLoginController(ILoginService iUserLoginService, IMessageService iMessageService) {
		this.loginService = iUserLoginService;
		this.iMessageService = iMessageService;
	}

	@PostMapping(path = "/OTPreAuthorizationLogin", consumes = "application/json", produces = "application/json")
	ResponseEntity<CommonResponseDTO> getOTPreAuthorizationLogin(
			@RequestBody OTPreAuthorizationLoginRequest loginRequest) {

		iMessageService.getMessage(Constant.OTPA_REF);

		CommonResponseDTO response = loginService.otpreauthorizationLogin(loginRequest);

		return new ResponseEntity<CommonResponseDTO>(response, HttpStatus.OK);

	}

	@PostMapping(path = "/GetOTPreAuthorizationUserDetails", consumes = "application/json", produces = "application/json")
	public ResponseEntity<UsrNameResponse> getOTPreAuthorizationUserDetails(@RequestBody UserLoginRequest usrRequest) {

		iMessageService.getMessage(Constant.OTPA_REF);

		UsrNameResponse response = loginService.userDetailsName(usrRequest);

		return new ResponseEntity<UsrNameResponse>(response, HttpStatus.OK);

	}

}

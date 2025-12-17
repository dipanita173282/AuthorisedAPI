/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import com.jcboe.otpreauthorization.exception.OTPreAuthorizationException;
import com.jcboe.otpreauthorization.model.request.OTPreAuthorizationLoginRequest;
import com.jcboe.otpreauthorization.model.request.UserLoginRequest;
import com.jcboe.otpreauthorization.model.response.CommonResponseDTO;
import com.jcboe.otpreauthorization.model.response.UsrNameResponse;
import com.jcboe.otpreauthorization.repo.LoginRepo;
import com.jcboe.otpreauthorization.utilities.Constant;
import com.jcboe.otpreauthorization.utilities.ConstantTimeSheetEntry;
import com.jcboe.otpreauthorization.utilities.Utility;

/**
 * 
 * Date: 26-May-2023 Class: TimeSheetEntryServiceImpl.java Purpose: use for time
 * sheet entry all service operations
 * 
 */

@Service
public class LoginServiceImpl implements ILoginService {

	private final Logger logger = LogManager.getLogger(LoginServiceImpl.class);

	private LoginRepo loginRepo;
	private Utility utility;

	public LoginServiceImpl() {
	}

	@Autowired
	public LoginServiceImpl(LoginRepo userLoginRepo, Utility utility) {
		this.loginRepo = userLoginRepo;
		this.utility = utility;
	}

	@Override
	public CommonResponseDTO otpreauthorizationLogin(OTPreAuthorizationLoginRequest loginRequest) {

		logger.info("Request for OTPreAuthorizationLogin API: \n{} ",
				utility.printJson(loginRequest) != null ? utility.printJson(loginRequest) : loginRequest.toString());

		List<Integer> otPreApprovalList = loginRepo.getOtimepreauthorizatioLoginDBCall(loginRequest);

		if (!CollectionUtils.isEmpty(otPreApprovalList)) {
			switch (otPreApprovalList.get(0)) {
			case 1:
				logger.info("Login successful.");
				return new CommonResponseDTO(true, Constant.getMessageMap().get(Constant.OTPA_EES),
						utility.responseDate(LocalDateTime.now()), otPreApprovalList, null, null, null, null, null,
						null);
			case -1:
				logger.info("Login User not eligible for OT Pre Authorization..");
				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.OTPA_UNG),
						utility.responseDate(LocalDateTime.now()), otPreApprovalList, null, null, null, null, null,
						null);

			case -2:
				logger.info("Invalid password.");
				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.OTPA_INP),
						utility.responseDate(LocalDateTime.now()), otPreApprovalList, null, null, null, null, null,
						null);
			default:
				logger.info("Unable to login.");
				return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.OTPA_URG),
						utility.responseDate(LocalDateTime.now()), otPreApprovalList, null, null, null, null, null,
						null);
			}

		} else {
			logger.info("Login successful.");
			return new CommonResponseDTO(false, Constant.getMessageMap().get(Constant.OTPA_EES),
					utility.responseDate(LocalDateTime.now()), new ArrayList<>(), null, null, null, null, null, null);
		}

	}

	@Override
	public UsrNameResponse userDetailsName(UserLoginRequest usrRequest) {

		logger.info("Response for GetUserDetails API: {} \n ",
				utility.printJson(usrRequest) != null ? utility.printJson(usrRequest) : usrRequest.toString());

		try {

			UsrNameResponse userDetailsDbCallResp = loginRepo.getUserNameDbCall(usrRequest);

			if (userDetailsDbCallResp != null && userDetailsDbCallResp.getStatusCode() == 1) {
				userDetailsDbCallResp.setSuccess(true);
				userDetailsDbCallResp.setMessage(Constant.getMessageMap().get(Constant.OTPA_EEA));
				return userDetailsDbCallResp;

			} else if (userDetailsDbCallResp != null && userDetailsDbCallResp.getStatusCode() == -1) {
				userDetailsDbCallResp.setSuccess(false);
				userDetailsDbCallResp.setMessage(Constant.getMessageMap().get(Constant.OTPA_EFN));
				return userDetailsDbCallResp;

			} else if (userDetailsDbCallResp != null && userDetailsDbCallResp.getStatusCode() == -2) {
				userDetailsDbCallResp.setSuccess(false);
				userDetailsDbCallResp.setMessage(Constant.getMessageMap().get(Constant.OTPA_EFR));
				return userDetailsDbCallResp;

			} else if (userDetailsDbCallResp != null && userDetailsDbCallResp.getStatusCode() == -3) {
				userDetailsDbCallResp.setSuccess(false);
				userDetailsDbCallResp.setMessage(Constant.getMessageMap().get(Constant.OTPA_EFX));
				return userDetailsDbCallResp;

			} else {
				logger.info("Unable to login because of login user does not exists.");
				UsrNameResponse failResponse = new UsrNameResponse();
				failResponse.setSuccess(false);
				failResponse.setMessage(Constant.getMessageMap().get(Constant.OTPA_EFR));
				return failResponse;
			}

		} catch (SQLException e) {
			logger.error("Request for GetUserName: {}\n", utility.printJson(usrRequest));
			logger.error("Error while interacting with database: {} {} ", e.getMessage(), e);
			throw new OTPreAuthorizationException(ConstantTimeSheetEntry.DATABASE_ERROR_MSG,
					ConstantTimeSheetEntry.DATABASE_ERROR_CODE);
		}
	}

}

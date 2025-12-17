/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.repo;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.util.CollectionUtils;

import com.jcboe.otpreauthorization.exception.OTPreAuthorizationException;
import com.jcboe.otpreauthorization.model.request.OTPreAuthorizationLoginRequest;
import com.jcboe.otpreauthorization.model.request.UserLoginRequest;
import com.jcboe.otpreauthorization.model.response.UsrNameResponse;
import com.jcboe.otpreauthorization.utilities.AESTimeSheetEntry;
import com.jcboe.otpreauthorization.utilities.Constant;
import com.jcboe.otpreauthorization.utilities.ConstantTimeSheetEntry;
import com.jcboe.otpreauthorization.utilities.Utility;

/*
 * 
 * Date: 25-May-2023
 * Class: UserLoginRepo.java
 * Purpose: time management entry data section all operation done from here
 * 
 * 
 */

@Repository
public class LoginRepo {

	private final Logger logger = LogManager.getLogger(LoginRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;
	private Utility utility;

	@Autowired
	public LoginRepo(final NamedParameterJdbcTemplate jdbcTemplate, Utility utility) {
		this.jdbcTemplate = jdbcTemplate;
		this.utility = utility;
	}

	public List<Integer> getOtimepreauthorizatioLoginDBCall(OTPreAuthorizationLoginRequest loginRequest) {
		logger.info("Calling db function fncGetOverTimePreApprovalLogin with parameter(s): {}",
				utility.printJson(loginRequest) != null ? utility.printJson(loginRequest) : loginRequest.toString());
		final String query = "SELECT * FROM \"fncGetOTPreAuthorizationLogin\"(:p_logged_empid,:p_logged_user_password, :p_app_abbvr)";

		Map<String, Object> params = new HashMap<>();
		long decryptedEmpId = 0;

		if (StringUtils.isNotEmpty(loginRequest.getLoggedInEmpId())) {
			decryptedEmpId = Long.parseLong(
					AESTimeSheetEntry.decrypt(loginRequest.getLoggedInEmpId(), ConstantTimeSheetEntry.SALT_AES));
			params.put("p_logged_empid", decryptedEmpId);
		} else {
			params.put("p_logged_empid", null);
		}

		params.put("p_logged_user_password", loginRequest.getLoggedInuserPassword());

		params.put("p_app_abbvr", loginRequest.getApplicationAbbvr());

		try {
			List<Integer> loginList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> Integer.valueOf(rs.getInt("StatusCode")));

			logger.info("Record(s) found-{}", loginList.size());

			return loginList;
		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database:{} {} ", e.getMessage(), e);
			throw new OTPreAuthorizationException(Constant.DATABASE_ERROR_MSG, Constant.DATABASE_ERROR_CODE);
		}

	}

	public UsrNameResponse getUserNameDbCall(UserLoginRequest usrRequest) throws SQLException {

		logger.info("Response for FncGetUserName API: {} \n ",
				utility.printJson(usrRequest) != null ? utility.printJson(usrRequest) : usrRequest.toString());

		final String query = "SELECT * FROM \"FncGetUserDetilsOtPreAuthorization\"(:p_user_id, :p_user_password)";
		try {

			long decryptedEmpId = 0;
			Map<String, Object> params = new HashMap<>();

			if (StringUtils.isNotEmpty(usrRequest.getUserId())) {
				decryptedEmpId = Long
						.parseLong(AESTimeSheetEntry.decrypt(usrRequest.getUserId(), ConstantTimeSheetEntry.SALT_AES));
			} else {
				decryptedEmpId = 0;
			}

			params.put("p_user_id", decryptedEmpId);
			params.put("p_user_password", usrRequest.getUserPassword());

			List<UsrNameResponse> userList = jdbcTemplate.query(query, params, (rs, rowNum) -> new UsrNameResponse(

					rs.getString("EmployeeID"),

					rs.getString("UserName"),

					rs.getString("FirstName"),

					rs.getString("MiddleName"),

					rs.getString("LastName"),

					rs.getString("LocationID"),

					rs.getString("Location"),

					rs.getBoolean("IsPasswordRequired"),

					rs.getString("ApplicationAbbreviation"),

					rs.getLong("StatusCode")

			));

			if (!CollectionUtils.isEmpty(userList)) {

				return userList.get(0);

			} else {
				return null;
			}

		} catch (DataAccessException | IllegalArgumentException e) {
			logger.error("Exception occured while interacting with database: {}{}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

}

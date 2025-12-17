/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.repo;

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

import com.jcboe.otpreauthorization.exception.OTPreAuthorizationException;
import com.jcboe.otpreauthorization.model.response.ApplicationConfiguration;
import com.jcboe.otpreauthorization.utilities.ConstantTimeSheetEntry;




/*
 * 
 * Date: 25-May-2023
 * Class: ApplicationConfigRepo.java
 * Purpose: to get Application information
 * 
 */

@Repository
public class ApplicationConfigRepo {

	private final Logger logger = LogManager.getLogger(ApplicationConfigRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	public ApplicationConfigRepo(final NamedParameterJdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	/*
	 * 
	 * Date: 25-May-2023
	 * Method: getApplicationDetails 
	 * Purpose: get user details of an user time sheet
	 *
	 */
	
	
	
	public List<ApplicationConfiguration> getRegistrationConfigValuesByKey(String configkeys) {

		final String query = "SELECT * FROM \"fncTimeMgmtConfigValuesByKey\"(:p_regkey)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_regkey", configkeys);

		try {
			List<ApplicationConfiguration> configList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new ApplicationConfiguration(

							rs.getInt("configurationId"),

							StringUtils.defaultString(rs.getString("configurationkey")),

							StringUtils.defaultString(rs.getString("configurationvalue")),

							rs.getBoolean("isactive"),

							StringUtils.defaultString(rs.getString("description"))));
			
			logger.info("Record(s) found-{}", configList.size());

			return configList;
		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database: {}{}" , e.getMessage(), e);
			throw new OTPreAuthorizationException(ConstantTimeSheetEntry.DATABASE_ERROR_MSG, ConstantTimeSheetEntry.DATABASE_ERROR_CODE);
		}
	}

}

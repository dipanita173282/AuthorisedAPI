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

import com.jcboe.otpreauthorization.model.request.OTPreAuthPrintContentReq;
import com.jcboe.otpreauthorization.model.request.TimeMgmtConfig;
import com.jcboe.otpreauthorization.model.response.ExportDataOverTimePreAuth;
import com.jcboe.otpreauthorization.utilities.AES;
import com.jcboe.otpreauthorization.utilities.Constant;
import com.jcboe.otpreauthorization.utilities.Utility;
/*
 * 
 * Date: 25-May-2023
 * Class: OTPreAuthDownloadPrintRepo.java
 * Purpose: get data for print
 * 
 * 
 */

@Repository
public class OTPreAuthDownloadPrintRepo {
	private final Logger logger = LogManager.getLogger(OTPreAuthDownloadPrintRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	public OTPreAuthDownloadPrintRepo(final NamedParameterJdbcTemplate jdbcTemplate, Utility utility) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<TimeMgmtConfig> getMgmtConfigValuesByKey(String configkeys) throws SQLException {
		logger.info("Calling db function fncTimeMgmtConfigValuesByKey with parameter(s): configkeys{}", configkeys);
		final String query = "SELECT * FROM \"fncTimeMgmtConfigValuesByKey\"(:p_regkey)";

		Map<String, Object> params = new HashMap<>();

		params.put("p_regkey", configkeys);

		try {
			List<TimeMgmtConfig> configList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new TimeMgmtConfig(rs.getInt("configurationId"),

							StringUtils.defaultString(rs.getString("configurationkey")),

							StringUtils.defaultString(rs.getString("configurationvalue")),

							rs.getBoolean("isactive"),

							rs.getString("description")

					));

			logger.info("Response received from the database.");

			return configList;
		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database: {}{}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<ExportDataOverTimePreAuth> getOverTimePreAuthReport(OTPreAuthPrintContentReq req) throws SQLException {

		final String query = "SELECT * FROM public.\"fncDownloadOTPreAuthorizationReport\"(:p_employee_id, :p_locationId, :p_fromdate, :p_todate, :p_status)";

		try {
			Map<String, Object> params = new HashMap<>();

			params.put("p_employee_id",
					(req.getEmployeeId() != null && !req.getEmployeeId().trim().isEmpty())
							? AES.decrypt(req.getEmployeeId(), Constant.SALT_AES)
							: null);

			params.put("p_locationId", req.getLocationId());
			params.put("p_fromdate", req.getFromDate());
			params.put("p_todate", req.getToDate());
			params.put("p_status", req.getStatus());

			logger.info("Template Name sent to DB: {}", req.getTemplateName());
			List<ExportDataOverTimePreAuth> dbRecords = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new ExportDataOverTimePreAuth(

							rs.getLong("employee_id"),

							StringUtils.defaultString(StringUtils.strip(rs.getString("employee_name"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("location_id"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("location"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("work_date"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("work_time"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("work_order"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("work_order_type"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("comments"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("status"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("status_value"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("submitted_by_name"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("submitted_date"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("approved_by_name"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("approved_on"))),

							rs.getDouble("emp_total_work"),

							rs.getDouble("loc_total_work"),

							rs.getDouble("all_total_work"),

							rs.getLong("location_counter"),

							rs.getLong("emp_total_counter")));

			logger.info("Response received from the database, total records: {}", dbRecords.size());
			return dbRecords;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database: {}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

}

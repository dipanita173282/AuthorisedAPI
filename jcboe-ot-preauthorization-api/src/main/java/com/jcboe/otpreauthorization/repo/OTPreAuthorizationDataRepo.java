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
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.jcboe.otpreauthorization.exception.OTPreAuthorizationException;
import com.jcboe.otpreauthorization.model.response.EmployeeIdAndName;
import com.jcboe.otpreauthorization.model.response.Location;
import com.jcboe.otpreauthorization.model.response.LookUpDetails;
import com.jcboe.otpreauthorization.model.response.OTEmployeeBasicDetails;
import com.jcboe.otpreauthorization.model.response.OTPreAuthorizationResponseData;
import com.jcboe.otpreauthorization.model.response.PreAuthorizationOTUpdateResponse;
import com.jcboe.otpreauthorization.model.response.UserLocationListDropdown;
import com.jcboe.otpreauthorization.utilities.AES;
import com.jcboe.otpreauthorization.utilities.Constant;

@Repository
public class OTPreAuthorizationDataRepo {

	private final Logger logger = LogManager.getLogger(OTPreAuthorizationDataRepo.class);

	private NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	public OTPreAuthorizationDataRepo(final NamedParameterJdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	public List<EmployeeIdAndName> getEmployeeDetails(Boolean getAllEmp) throws SQLException {
		logger.info("Fetching all employee details by calling function fncGetEmployeeDetails with param-{}", getAllEmp);

		final String query = "SELECT * FROM \"fncGetEmployeeDetails\"(:p_isgetallemp)";

		AtomicInteger counter = new AtomicInteger(1);
		Map<String, Object> params = new HashMap<>();
		params.put("p_isgetallemp", getAllEmp);

		try {

			List<EmployeeIdAndName> listEmployee = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new EmployeeIdAndName(

							counter.getAndIncrement(),

							rs.getLong("EmployeeID"),

							StringUtils.defaultString(StringUtils.strip(rs.getString("employeeName"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("locationid"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("location_val")))

					)

			);

			logger.info("Response received fromDB. Record(s) found-{}", listEmployee.size());

			return listEmployee;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database:{}{}", e, e);
			throw new SQLException(e);
		}
	}

	public List<OTPreAuthorizationResponseData> getOTPreAuthorizationData(String employeeId, String loggedInEmpId,
			String status, String locationId) throws SQLException {
		logger.info(
				"Fetching OT Pre-Authorization data by calling function fncGetOTPreAuthorizationData with params - employeeId: {}, loggedInEmpId: {}, status: {}, locationId: {}",
				employeeId, loggedInEmpId, status, locationId);

		final String query = "SELECT * FROM \"fncGetOTPreAuthorizationData\"(:p_employee_id, :p_fromdate, :p_todate, :p_locationId,:p_logged_in_emp_id, :p_status)";

		AtomicInteger counter = new AtomicInteger(1);
		Map<String, Object> params = new HashMap<>();
		params.put("p_employee_id",
				(employeeId != null && !employeeId.trim().isEmpty()) ? AES.decrypt(employeeId, Constant.SALT_AES)
						: null);

		params.put("p_logged_in_emp_id",
				(loggedInEmpId != null && !loggedInEmpId.trim().isEmpty())
						? AES.decrypt(loggedInEmpId, Constant.SALT_AES)
						: null);
		params.put("p_fromdate", null);
		params.put("p_locationId", locationId);
		params.put("p_todate", null);
		params.put("p_status", status);

		try {
			List<OTPreAuthorizationResponseData> listData = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new OTPreAuthorizationResponseData(

							counter.getAndIncrement(),

							counter.getAndIncrement(),

							rs.getString("EmployeeID"),

							rs.getString("WorkDate"),

							rs.getString("WorkTime"),

							rs.getString("Location"),

							rs.getString("LocationID"),

							rs.getString("Comments"),

							rs.getString("WorkOrder"),

							rs.getString("WorkOrderType"),

							rs.getLong("OTRequestSubmitID"),

							rs.getString("SubmittedByName"),

							rs.getString("SubmittedDate"),

							rs.getString("Approvedby"),

							rs.getString("ApprovedByName"),

							rs.getString("Approvedon"),

							rs.getString("SubmittedBy"),

							rs.getString("Status"),

							rs.getString("StatusValue")));

			logger.info("Response received from DB. Record(s) found - {}", listData.size());
			return listData;

		} catch (DataAccessException e) {
			logger.error("Exception occurred while interacting with database: {}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<Location> getLocationListDetails(String loggedInEmpId) throws SQLException {
		logger.info("Calling db function fncGetLocationList :");
		final String query = "SELECT * FROM \"fncGetUserLocationRoleWiseOTAurth\"(:p_loggedemp_id)";

		Map<String, Object> params = new HashMap<>();
		params.put("p_loggedemp_id",
				(loggedInEmpId != null && !loggedInEmpId.trim().isEmpty())
						? AES.decrypt(loggedInEmpId, Constant.SALT_AES)
						: null);

		try {
			AtomicInteger atomicInt = new AtomicInteger(0);
			List<Location> locationList = jdbcTemplate.query(query, params, (rs, rowNum) -> new Location(

					atomicInt.incrementAndGet(),

					rs.getString("LocationID"),

					rs.getString("Location"),

					rs.getBoolean("Active"),

					rs.getString("LocationType"),

					rs.getLong("UpdatedBy") > 0
							? AES.encrypt(String.valueOf(rs.getLong("UpdatedBy")), Constant.SALT_AES)
							: String.valueOf(rs.getLong("UpdatedBy")),

					rs.getString("UpdatedOn"))

			);

			logger.info("Response received from the database.Record(s) -{}", locationList.size());
			return locationList;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database:{}{}", e, e);
			throw new SQLException(e);
		}
	}

	public List<LookUpDetails> getStatuswiseDataRepoCall(String loggedInEmpId, String calledFrom) throws SQLException {

		final String query = "SELECT * FROM \"fncGetLookupValueForOTPreAuth\"(:p_lookupTypes,:p_lookupAbbreviation)";

		try {

			Map<String, Object> params = new HashMap<>();

			params.put("p_lookupTypes", loggedInEmpId);
			params.put("p_lookupAbbreviation", calledFrom);

			AtomicInteger autoIncrement = new AtomicInteger(1);

			List<LookUpDetails> statusList = jdbcTemplate.query(query, params, (rs, rowNum) -> new LookUpDetails(

					autoIncrement.getAndIncrement(),

					rs.getString("lookuptype"),

					rs.getInt("lookupvalueid"),

					rs.getString("lookupvalue"),

					rs.getString("lookupabbreviation"),

					rs.getString("lookupdescription"),

					34,

					null,

					null

			));

			logger.info("Response received from the database.Record(s)-{}", statusList.size());

			return statusList;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database.{} {}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<OTEmployeeBasicDetails> getEmployeeBasicDetails(String employeeId, String loggegEmployeeId)
			throws SQLException {

		final String query = "SELECT * FROM \"fncGetEmployeeDetailsByEmpID\"(:p_employee_id,:p_loggedemp_id)";

		try {

			Map<String, Object> params = new HashMap<>();

			params.put("p_employee_id",
					(employeeId != null && !employeeId.trim().isEmpty()) ? AES.decrypt(employeeId, Constant.SALT_AES)
							: null);
			params.put("p_loggedemp_id",
					(loggegEmployeeId != null && !loggegEmployeeId.trim().isEmpty())
							? AES.decrypt(loggegEmployeeId, Constant.SALT_AES)
							: null);

			List<OTEmployeeBasicDetails> statusList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new OTEmployeeBasicDetails(

							rs.getString("firstName"),

							rs.getString("LastName"),

							rs.getString("location")));

			logger.info("Response received from the database.Record(s)-{}", statusList.size());

			return statusList;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database.{} {}", e.getMessage(), e);
			throw new SQLException(e);
		}
	}

	public List<PreAuthorizationOTUpdateResponse> updateOverPreAuthorizationData(String otPreApproveData) {

		final String query = "SELECT * FROM \"fncUpdateOTPreAuthorizationData\"(:p_input_xml)";
		Map<String, Object> params = new HashMap<>();
		params.put("p_input_xml", otPreApproveData);

		try {
			List<PreAuthorizationOTUpdateResponse> approvalChainDataList = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new PreAuthorizationOTUpdateResponse(rs.getLong("OTReqSubmitID"),
							rs.getLong("OTAuthorisationID"), rs.getString("Status")));

			logger.info("Record(s) found-{}", approvalChainDataList.size());

			return approvalChainDataList;
		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database:{} {} ", e.getMessage(), e);
			throw new OTPreAuthorizationException(Constant.DATABASE_ERROR_MSG, Constant.DATABASE_ERROR_CODE);
		}

	}

	public List<EmployeeIdAndName> getAllEmployeeForQuickTsPage(String loggedInemployeeId, String locationId,
			String selectedActType, String program, String workDate) throws SQLException {

		try {
			final String query = "SELECT * FROM \"fncGetAllEmployeeForQuickTSPage\"(:p_loggedin_user_id,:p_location_Id"
					+ " ,:p_activity_type,:p_program,:p_workdate)";

			AtomicInteger counter = new AtomicInteger(1);

			Map<String, Object> params = new HashMap<>();
			if (StringUtils.isEmpty(StringUtils.strip(loggedInemployeeId))) {
				params.put("p_loggedin_user_id", 0);
			} else {
				params.put("p_loggedin_user_id", AES.decrypt(loggedInemployeeId, Constant.SALT_AES));
			}
			params.put("p_location_Id", locationId);
			params.put("p_activity_type", selectedActType);
			params.put("p_program", program);
			params.put("p_workdate", workDate);

			return jdbcTemplate.query(query, params, (rs, rowNum) -> new EmployeeIdAndName(

					counter.getAndIncrement(),

					rs.getLong("EmployeeID"),

					StringUtils.defaultString(StringUtils.strip(rs.getString("employeeName"))),

					StringUtils.defaultString(StringUtils.strip(rs.getString("locationid"))),

					StringUtils.defaultString(StringUtils.strip(rs.getString("location_val"))),

					StringUtils.defaultString(StringUtils.strip(rs.getString("first_name"))),

					StringUtils.defaultString(StringUtils.strip(rs.getString("middle_name"))),

					StringUtils.defaultString(StringUtils.strip(rs.getString("last_name")))

			));

		} catch (DataAccessException e) {
			logger.error(
					"Exception occured while fetching Employee records with "
							+ "loggedInemployeeId:{} and selectedActType:{}",
					loggedInemployeeId, locationId, selectedActType);
			logger.error("Exception occured while interacting with database:{} {}", e, e);
			throw new SQLException(e);
		}
	}

	public List<UserLocationListDropdown> getRoleWiseUserLocationForDropdown(int applicationId,
			String loggedInemployeeId, String statusCode, String pageAbbrv, String activityType, String calledFrom,
			String locationId, long activityId, long empIdDecrypted, String program) throws SQLException {

		logger.info("Fetching record from DB using function fncGetUserLocationRoleWise...");

		final String query = "SELECT * FROM \"fncGetUserLocationRoleWise\"(:p_application_id, :p_loggedInEmp, :p_status ,"
				+ " :p_page_abbvr, :p_activity_type, :p_called_from, :p_location_id, :p_activity_id, :p_search_emp_id, :p_program)";
		try {

			Map<String, Object> params = new HashMap<>();

			params.put("p_application_id", applicationId);
			params.put("p_loggedInEmp", AES.decrypt(loggedInemployeeId, Constant.SALT_AES));
			params.put("p_status", statusCode);
			params.put("p_page_abbvr", pageAbbrv);
			params.put("p_activity_type", activityType);
			params.put("p_called_from", calledFrom);
			params.put("p_location_id", locationId);
			params.put("p_activity_id", activityId);
			params.put("p_search_emp_id", empIdDecrypted);
			params.put("p_program", program);

			AtomicInteger atomicInt = new AtomicInteger(0);

			List<UserLocationListDropdown> roleWiseLocListDBResp = jdbcTemplate.query(query, params,
					(rs, rowNum) -> new UserLocationListDropdown(

							atomicInt.incrementAndGet(),

							"",

							"",

							"",

							"",

							StringUtils.defaultString(StringUtils.strip(rs.getString("LocationID"))),

							StringUtils.defaultString(StringUtils.strip(rs.getString("Location"))),

							rs.getString("SelectedLoc")

					));

			logger.info("Response received from the database.Location List count-{}", roleWiseLocListDBResp.size());
			return roleWiseLocListDBResp;

		} catch (DataAccessException e) {
			logger.error("Exception occured while interacting with database:{}, {} ", e.getMessage(), e);
			throw new SQLException(e);
		}

	}

}

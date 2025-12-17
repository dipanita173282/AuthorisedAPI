package com.jcboe.otpreauthorization.repo;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.jcboe.otpreauthorization.model.request.OTPreAuthPrintContentReq;
import com.jcboe.otpreauthorization.model.request.TimeMgmtConfig;
import com.jcboe.otpreauthorization.model.response.ExportDataOverTimePreAuth;
import com.jcboe.otpreauthorization.utilities.Utility;

@SpringBootTest
class OTPreAuthDownloadPrintRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private OTPreAuthDownloadPrintRepo repo;

	@MockBean
	private Utility utility;

	@SuppressWarnings("unchecked")
	@Test
	void testGetMgmtConfigValuesByKey() throws SQLException {
		String configKey = "TEST_KEY";

		repo = new OTPreAuthDownloadPrintRepo(jdbcTemplate, utility);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<org.springframework.jdbc.core.RowMapper<TimeMgmtConfig>>any()))
				.thenAnswer(invocation -> {
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getInt("configurationId")).thenReturn(101);
					Mockito.when(rs.getString("configurationkey")).thenReturn(configKey);
					Mockito.when(rs.getString("configurationvalue")).thenReturn("TestValue");
					Mockito.when(rs.getBoolean("isactive")).thenReturn(true);
					Mockito.when(rs.getString("description")).thenReturn("Test description");

					List<TimeMgmtConfig> list = new ArrayList<>();
					list.add(new TimeMgmtConfig(rs.getInt("configurationId"),
							StringUtils.defaultString(rs.getString("configurationkey")),
							StringUtils.defaultString(rs.getString("configurationvalue")), rs.getBoolean("isactive"),
							rs.getString("description")));
					return list;
				});

		repo.getMgmtConfigValuesByKey(configKey);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetMgmtConfigValuesByKeyDBExcp() throws SQLException {
		String configKey = "TEST_KEY";

		repo = new OTPreAuthDownloadPrintRepo(jdbcTemplate, utility);

		when(jdbcTemplate.query(any(String.class), any(Map.class), any(org.springframework.jdbc.core.RowMapper.class)))
				.thenThrow(new DataAccessException("Mocked DataAccessException") {
					private static final long serialVersionUID = 1L;
				});

		try {
			repo.getMgmtConfigValuesByKey(configKey);
		} catch (SQLException e) {
			// Expected exception
		}
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetOverTimePreAuthReport() throws SQLException {
		OTPreAuthPrintContentReq req = new OTPreAuthPrintContentReq();
		req.setEmployeeId("123");
		req.setLocationId("LOC1");
		req.setFromDate("2025-01-01");
		req.setToDate("2025-01-31");
		req.setStatus("APPROVED");

		repo = new OTPreAuthDownloadPrintRepo(jdbcTemplate, utility);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<org.springframework.jdbc.core.RowMapper<ExportDataOverTimePreAuth>>any()))
				.thenAnswer(invocation -> {
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getLong("employee_id")).thenReturn(1L);
					Mockito.when(rs.getString("employee_name")).thenReturn("John Doe");
					Mockito.when(rs.getString("location_id")).thenReturn("LOC1");
					Mockito.when(rs.getString("location")).thenReturn("HQ");
					Mockito.when(rs.getString("work_date")).thenReturn("2025-01-01");
					Mockito.when(rs.getString("work_time")).thenReturn("8");
					Mockito.when(rs.getString("work_order")).thenReturn("WO123");
					Mockito.when(rs.getString("work_order_type")).thenReturn("TypeA");
					Mockito.when(rs.getString("comments")).thenReturn("None");
					Mockito.when(rs.getString("status")).thenReturn("Approved");
					Mockito.when(rs.getString("status_value")).thenReturn("0");
					Mockito.when(rs.getString("submitted_by_name")).thenReturn("Admin");
					Mockito.when(rs.getString("submitted_date")).thenReturn("2025-01-01");
					Mockito.when(rs.getString("approved_by_name")).thenReturn("Manager");
					Mockito.when(rs.getString("approved_on")).thenReturn("2025-01-02");
					Mockito.when(rs.getDouble("emp_total_work")).thenReturn(8.0);
					Mockito.when(rs.getDouble("loc_total_work")).thenReturn(80.0);
					Mockito.when(rs.getDouble("all_total_work")).thenReturn(800.0);
					Mockito.when(rs.getLong("location_counter")).thenReturn(10L);
					Mockito.when(rs.getLong("emp_total_counter")).thenReturn(1L);

					List<ExportDataOverTimePreAuth> list = new ArrayList<>();
					list.add(new ExportDataOverTimePreAuth(rs.getLong("employee_id"), rs.getString("employee_name"),
							rs.getString("location_id"), rs.getString("location"), rs.getString("work_date"),
							rs.getString("work_time"), rs.getString("work_order"), rs.getString("work_order_type"),
							rs.getString("comments"), rs.getString("status"), rs.getString("status_value"),
							rs.getString("submitted_by_name"), rs.getString("submitted_date"),
							rs.getString("approved_by_name"), rs.getString("approved_on"),
							rs.getDouble("emp_total_work"), rs.getDouble("loc_total_work"),
							rs.getDouble("all_total_work"), rs.getLong("location_counter"),
							rs.getLong("emp_total_counter")));
					return list;
				});

		repo.getOverTimePreAuthReport(req);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetOverTimePreAuthReportDBExcp() throws SQLException {
		OTPreAuthPrintContentReq req = new OTPreAuthPrintContentReq();
		repo = new OTPreAuthDownloadPrintRepo(jdbcTemplate, utility);

		when(jdbcTemplate.query(any(String.class), any(Map.class), any(org.springframework.jdbc.core.RowMapper.class)))
				.thenThrow(new DataAccessException("Mocked DataAccessException") {
					private static final long serialVersionUID = 1L;
				});

		try {
			repo.getOverTimePreAuthReport(req);
		} catch (SQLException e) {
			// Expected exception
		}
	}
}

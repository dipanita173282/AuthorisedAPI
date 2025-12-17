package com.jcboe.otpreauthorization.repo;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.jcboe.otpreauthorization.model.response.EmployeeIdAndName;
import com.jcboe.otpreauthorization.model.response.Location;
import com.jcboe.otpreauthorization.model.response.LookUpDetails;
import com.jcboe.otpreauthorization.model.response.OTEmployeeBasicDetails;
import com.jcboe.otpreauthorization.model.response.OTPreAuthorizationResponseData;
import com.jcboe.otpreauthorization.model.response.PreAuthorizationOTUpdateResponse;

@SpringBootTest
class OTPreAuthorizationDataRepoTest {

    @MockBean
    private NamedParameterJdbcTemplate jdbcTemplate;

    @InjectMocks
    private OTPreAuthorizationDataRepo repo;

    @SuppressWarnings("unchecked")
	@Test
    void testGetEmployeeDetails() throws SQLException {

        Mockito.when(jdbcTemplate.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<EmployeeIdAndName>>any()
        )).thenAnswer(invocation -> {

            RowMapper<EmployeeIdAndName> mapper = invocation.getArgument(2);
            ResultSet rs = Mockito.mock(ResultSet.class);

            Mockito.when(rs.getLong("EmployeeID")).thenReturn(1001L);
            Mockito.when(rs.getString("employeeName")).thenReturn("John Doe");
            Mockito.when(rs.getString("locationid")).thenReturn("LOC1");
            Mockito.when(rs.getString("location_val")).thenReturn("Location 1");

            List<EmployeeIdAndName> list = new ArrayList<>();
            list.add(mapper.mapRow(rs, 0));
            return list;
        });

        List<EmployeeIdAndName> response = repo.getEmployeeDetails(true);

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("John Doe", response.get(0).getEmployeeName());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testGetEmployeeDetails_DBException() throws SQLException {
        when(jdbcTemplate.query(any(String.class), any(Map.class), any(RowMapper.class)))
                .thenThrow(new DataAccessException("DB ERROR") {

					/**
					 * 
					 */
					private static final long serialVersionUID = 1L;});

        List<EmployeeIdAndName> response = repo.getEmployeeDetails(true);

        assertNotNull(response);
        assertEquals(0, response.size());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testGetOTPreAuthorizationData() throws SQLException {

        Mockito.when(jdbcTemplate.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<OTPreAuthorizationResponseData>>any()
        )).thenAnswer(invocation -> {

            RowMapper<OTPreAuthorizationResponseData> mapper = invocation.getArgument(2);
            ResultSet rs = Mockito.mock(ResultSet.class);

            Mockito.when(rs.getString("EmployeeID")).thenReturn("1001");
            Mockito.when(rs.getString("WorkDate")).thenReturn("2025-11-14");
            Mockito.when(rs.getString("WorkTime")).thenReturn("08:00-12:00");
            Mockito.when(rs.getString("Location")).thenReturn("Location 1");
            Mockito.when(rs.getString("LocationID")).thenReturn("LOC1");

            List<OTPreAuthorizationResponseData> list = new ArrayList<>();
            list.add(mapper.mapRow(rs, 0));
            return list;
        });

        List<OTPreAuthorizationResponseData> response =
                repo.getOTPreAuthorizationData("enc", "log", "A", "LOC1");

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("1001", response.get(0).getEmployeeID());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testGetOTPreAuthorizationData_DBException() throws SQLException {
        when(jdbcTemplate.query(any(String.class), any(Map.class), any(RowMapper.class)))
                .thenThrow(new DataAccessException("DB ERROR") {

					/**
					 * 
					 */
					private static final long serialVersionUID = 1L;});

        List<OTPreAuthorizationResponseData> response =
                repo.getOTPreAuthorizationData("enc", "log", "A", "LOC1");

        assertNotNull(response);
        assertEquals(0, response.size());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testUpdateOverPreAuthorizationData() throws SQLException {

        Mockito.when(jdbcTemplate.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<PreAuthorizationOTUpdateResponse>>any()
        )).thenAnswer(invocation -> {

            RowMapper<PreAuthorizationOTUpdateResponse> mapper = invocation.getArgument(2);
            ResultSet rs = Mockito.mock(ResultSet.class);

            Mockito.when(rs.getLong("OTReqSubmitID")).thenReturn(10L);
            Mockito.when(rs.getString("Status")).thenReturn("Approved");

            List<PreAuthorizationOTUpdateResponse> list = new ArrayList<>();
            list.add(mapper.mapRow(rs, 0));
            return list;
        });

        List<PreAuthorizationOTUpdateResponse> response = repo.updateOverPreAuthorizationData("<xml>");

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("Approved", response.get(0).getStatus());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testUpdateOverPreAuthorizationData_DBException() {
        when(jdbcTemplate.query(any(String.class), any(Map.class), any(RowMapper.class)))
                .thenThrow(new DataAccessException("ERR") {

					/**
					 * 
					 */
					private static final long serialVersionUID = 1L;});

        List<PreAuthorizationOTUpdateResponse> response =
                repo.updateOverPreAuthorizationData("<xml>");

        assertNotNull(response);
        assertEquals(0, response.size());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testGetEmployeeBasicDetails() throws SQLException {

        Mockito.when(jdbcTemplate.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<OTEmployeeBasicDetails>>any()
        )).thenAnswer(invocation -> {

            RowMapper<OTEmployeeBasicDetails> mapper = invocation.getArgument(2);
            ResultSet rs = Mockito.mock(ResultSet.class);

            Mockito.when(rs.getString("firstName")).thenReturn("John");
            Mockito.when(rs.getString("LastName")).thenReturn("Doe");

            List<OTEmployeeBasicDetails> list = new ArrayList<>();
            list.add(mapper.mapRow(rs, 0));
            return list;
        });

        List<OTEmployeeBasicDetails> response =
                repo.getEmployeeBasicDetails("encEmp", "encLog");

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("John", response.get(0).getFirstName());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testGetEmployeeBasicDetails_DBException() throws SQLException {
        when(jdbcTemplate.query(any(String.class), any(Map.class), any(RowMapper.class)))
                .thenThrow(new DataAccessException("ERR") {

					/**
					 * 
					 */
					private static final long serialVersionUID = 2769847024024121358L;});

        List<OTEmployeeBasicDetails> response =
                repo.getEmployeeBasicDetails("encEmp", "encLog");

        assertNotNull(response);
        assertEquals(0, response.size());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testGetLocationListDetails() throws SQLException {

        Mockito.when(jdbcTemplate.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<Location>>any()
        )).thenAnswer(invocation -> {

            RowMapper<Location> mapper = invocation.getArgument(2);
            ResultSet rs = Mockito.mock(ResultSet.class);

            Mockito.when(rs.getString("LocationID")).thenReturn("LOC1");
            Mockito.when(rs.getString("Location")).thenReturn("Location 1");

            List<Location> list = new ArrayList<>();
            list.add(mapper.mapRow(rs, 0));
            return list;
        });

        List<Location> response = repo.getLocationListDetails("encLog");

        assertNotNull(response);
        assertEquals(1, response.size());
        assertEquals("LOC1", response.get(0).getLocationId());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testGetLocationListDetails_DBException() throws SQLException {
        when(jdbcTemplate.query(any(String.class), any(Map.class), any(RowMapper.class)))
                .thenThrow(new DataAccessException("ERR") {

					/**
					 * 
					 */
					private static final long serialVersionUID = -9098370424041432023L;});

        List<Location> response = repo.getLocationListDetails("encLog");

        assertNotNull(response);
        assertEquals(0, response.size());
    }

  
    @SuppressWarnings("unchecked")
	@Test
    void testGetStatuswiseDataRepoCall() throws SQLException {

        Mockito.when(jdbcTemplate.query(
                Mockito.anyString(),
                Mockito.any(Map.class),
                ArgumentMatchers.<RowMapper<LookUpDetails>>any()
        )).thenAnswer(invocation -> {

            RowMapper<LookUpDetails> mapper = invocation.getArgument(2);
            ResultSet rs = Mockito.mock(ResultSet.class);

            Mockito.when(rs.getInt("lookupvalueid")).thenReturn(10);
            Mockito.when(rs.getString("lookupvalue")).thenReturn("VAL");

            List<LookUpDetails> list = new ArrayList<>();
            list.add(mapper.mapRow(rs, 0));
            return list;
        });

        List<LookUpDetails> response = repo.getStatuswiseDataRepoCall("T", "A");

        assertNotNull(response);
        assertEquals(1, response.size());
    }

    @SuppressWarnings("unchecked")
	@Test
    void testGetStatuswiseDataRepoCall_DBException() throws SQLException {
        when(jdbcTemplate.query(any(String.class), any(Map.class), any(RowMapper.class)))
                .thenThrow(new DataAccessException("ERR") {

					/**
					 * 
					 */
					private static final long serialVersionUID = 7227034426023911575L;});

        List<LookUpDetails> response = repo.getStatuswiseDataRepoCall("T", "A");

        assertNotNull(response);
        assertEquals(0, response.size());
    }
}

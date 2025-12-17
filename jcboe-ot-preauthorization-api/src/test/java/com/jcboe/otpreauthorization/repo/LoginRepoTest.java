package com.jcboe.otpreauthorization.repo;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.jcboe.otpreauthorization.model.request.OTPreAuthorizationLoginRequest;
import com.jcboe.otpreauthorization.model.request.UserLoginRequest;
import com.jcboe.otpreauthorization.model.response.UsrNameResponse;
import com.jcboe.otpreauthorization.utilities.Utility;

@SpringBootTest
class LoginRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@MockBean
	private Utility utility;

	@InjectMocks
	private LoginRepo loginRepo;

	@SuppressWarnings("unchecked")
	@Test
	void testGetOtimepreauthorizatioLoginDBCall() {
		OTPreAuthorizationLoginRequest loginRequest = new OTPreAuthorizationLoginRequest();
		loginRequest.setLoggedInEmpId("encryptedEmpId");
		loginRequest.setLoggedInuserPassword("password");
		loginRequest.setApplicationAbbvr("APP");

		loginRepo = new LoginRepo(jdbcTemplate, utility);

		// Mock query result
		when(jdbcTemplate.query(
				Mockito.anyString(),
				Mockito.any(Map.class),
				ArgumentMatchers.<org.springframework.jdbc.core.RowMapper<Integer>>any()
		)).thenAnswer(invocation -> {
			List<Integer> list = new ArrayList<>();
			list.add(1);
			return list;
		});

		loginRepo.getOtimepreauthorizatioLoginDBCall(loginRequest);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetOtimepreauthorizatioLoginDBCallDBExcp() {
		OTPreAuthorizationLoginRequest loginRequest = new OTPreAuthorizationLoginRequest();
		loginRequest.setLoggedInEmpId("encryptedEmpId");
		loginRequest.setLoggedInuserPassword("password");
		loginRequest.setApplicationAbbvr("APP");

		loginRepo = new LoginRepo(jdbcTemplate, utility);

		when(jdbcTemplate.query(
				any(String.class),
				any(Map.class),
				any(org.springframework.jdbc.core.RowMapper.class)
		)).thenThrow(new DataAccessException("Mocked DataAccessException") {
			private static final long serialVersionUID = 1L;
		});

		try {
			loginRepo.getOtimepreauthorizatioLoginDBCall(loginRequest);
		} catch (Exception e) {
			// expected
		}
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserNameDbCall() throws SQLException {
		UserLoginRequest usrRequest = new UserLoginRequest();
		usrRequest.setUserId("encryptedEmpId");
		usrRequest.setUserPassword("password");

		loginRepo = new LoginRepo(jdbcTemplate, utility);

		when(jdbcTemplate.query(
				Mockito.anyString(),
				Mockito.any(Map.class),
				ArgumentMatchers.<org.springframework.jdbc.core.RowMapper<UsrNameResponse>>any()
		)).thenAnswer(invocation -> {

			List<UsrNameResponse> list = new ArrayList<>();
			list.add(new UsrNameResponse(
					"1001",
					"JohnDoe",
					"John",
					"M",
					"Doe",
					"LOC1",
					"Location 1",
					true,
					"APP",
					0L
			));
			return list;
		});

		loginRepo.getUserNameDbCall(usrRequest);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetUserNameDbCallDBExcp() throws SQLException {
		UserLoginRequest usrRequest = new UserLoginRequest();
		usrRequest.setUserId("encryptedEmpId");
		usrRequest.setUserPassword("password");

		loginRepo = new LoginRepo(jdbcTemplate, utility);

		when(jdbcTemplate.query(
				any(String.class),
				any(Map.class),
				any(org.springframework.jdbc.core.RowMapper.class)
		)).thenThrow(new DataAccessException("Mocked DataAccessException") {
			private static final long serialVersionUID = 1L;
		});

		try {
			loginRepo.getUserNameDbCall(usrRequest);
		} catch (SQLException e) {
			// expected
		}
	}
}

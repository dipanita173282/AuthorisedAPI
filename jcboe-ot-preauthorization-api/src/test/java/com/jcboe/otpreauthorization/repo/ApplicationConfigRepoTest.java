package com.jcboe.otpreauthorization.repo;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.sql.ResultSet;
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

import com.jcboe.otpreauthorization.exception.OTPreAuthorizationException;
import com.jcboe.otpreauthorization.model.response.ApplicationConfiguration;

@SpringBootTest
class ApplicationConfigRepoTest {

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@InjectMocks
	private ApplicationConfigRepo applicationConfigRepo;

	@SuppressWarnings("unchecked")
	@Test
	void testGetRegistrationConfigValuesByKey() {
		String configKey = "TEST_KEY";

		applicationConfigRepo = new ApplicationConfigRepo(jdbcTemplate);

		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<org.springframework.jdbc.core.RowMapper<ApplicationConfiguration>>any()))
				.thenAnswer(invocation -> {

					ResultSet rs = Mockito.mock(ResultSet.class);
					Mockito.when(rs.getInt("configurationId")).thenReturn(101);
					Mockito.when(rs.getString("configurationkey")).thenReturn(configKey);
					Mockito.when(rs.getString("configurationvalue")).thenReturn("TestValue");
					Mockito.when(rs.getBoolean("isactive")).thenReturn(true);
					Mockito.when(rs.getString("description")).thenReturn("Test description");

					List<ApplicationConfiguration> list = new ArrayList<>();
					list.add(new ApplicationConfiguration(rs.getInt("configurationId"),
							StringUtils.defaultString(rs.getString("configurationkey")),
							StringUtils.defaultString(rs.getString("configurationvalue")), rs.getBoolean("isactive"),
							StringUtils.defaultString(rs.getString("description"))));
					return list;
				});

		applicationConfigRepo.getRegistrationConfigValuesByKey(configKey);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testGetRegistrationConfigValuesByKeyDBExcp() {
		String configKey = "TEST_KEY";

		applicationConfigRepo = new ApplicationConfigRepo(jdbcTemplate);

		when(jdbcTemplate.query(any(String.class), any(Map.class), any(org.springframework.jdbc.core.RowMapper.class)))
				.thenThrow(new DataAccessException("Mocked DataAccessException") {
					private static final long serialVersionUID = 1L;
				});

		try {
			applicationConfigRepo.getRegistrationConfigValuesByKey(configKey);
		} catch (OTPreAuthorizationException e) {
			// Expected exception
		}
	}
}

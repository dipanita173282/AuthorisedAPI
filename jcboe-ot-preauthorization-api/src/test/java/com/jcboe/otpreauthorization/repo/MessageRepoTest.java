package com.jcboe.otpreauthorization.repo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;

import com.jcboe.otpreauthorization.model.response.Message;

@SpringBootTest
class MessageRepoTest {

	@InjectMocks
	private MessageRepo messageRepo;

	@MockBean
	private NamedParameterJdbcTemplate jdbcTemplate;

	@BeforeEach
	void setUp() {
		messageRepo = new MessageRepo(jdbcTemplate);
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetMessages() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Message>>any())).thenAnswer((invocation) -> {

					RowMapper<Message> rowMapper = (RowMapper<Message>) invocation.getArgument(2);
					ResultSet rs = Mockito.mock(ResultSet.class);

					Mockito.when(rs.getString(ArgumentMatchers.eq("messagetext"))).thenReturn("");

					List<Message> users = new ArrayList<Message>();
					users.add(rowMapper.mapRow(rs, 0));
					return users;
				});

		messageRepo.getMessages("API REF");
	}

	@SuppressWarnings("unchecked")
	@Test
	void testgetMessagesExcp() throws SQLException {
		Mockito.when(jdbcTemplate.query(Mockito.anyString(), Mockito.any(Map.class),
				ArgumentMatchers.<RowMapper<Message>>any())).thenThrow(new DataAccessException(null) {

					private static final long serialVersionUID = 7851411786154654067L;

				});

		messageRepo.getMessages("API REF");
	}

}

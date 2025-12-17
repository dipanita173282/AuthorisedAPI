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

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.jcboe.otpreauthorization.model.response.Message;

/**
 * 
 * 
 * Date: 09-Dec-2022 Class: MessageRepo.java Purpose: fetch message details
 *
 */
@Repository
public class MessageRepo {

	private final Logger logger = LogManager.getLogger(MessageRepo.class);
	private NamedParameterJdbcTemplate jdbcTemplate;

	@Autowired
	public MessageRepo(final NamedParameterJdbcTemplate jdbcTemplate) {
		this.jdbcTemplate = jdbcTemplate;
	}

	/*
	 * 
	 * Date: 09-Dec-2022 Method: getMessages Purpose:getMessages fect messgae
	 * details
	 *
	 */
	public List<Message> getMessages(String apiRef) throws SQLException {

		final String query = "select * from \"fncGetMessage\"(:p_apiref)";
		try {
			Map<String, Object> params = new HashMap<>();
			params.put("p_apiref", apiRef);

			List<Message> messages = jdbcTemplate.query(query, params, (rs, rowNum) -> new Message(

					rs.getInt("messageid"), rs.getString("apiref"), rs.getString("messageref"),
					rs.getString("messagetext"), rs.getString("messagetype")));
			
			logger.info("Record(s) found-{}", messages.size());

			return messages;
		} catch (DataAccessException e) {
			throw new SQLException(e);
		}
	}

}

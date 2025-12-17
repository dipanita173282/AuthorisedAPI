/*
 * Copyright (C) YYYY-YYYY XXXXXXXXXXXXX
 * mailto:AAAA@DDDD.COM
 *
 */
package com.jcboe.otpreauthorization.service;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jcboe.otpreauthorization.exception.OTPreAuthorizationException;
import com.jcboe.otpreauthorization.model.response.Message;
import com.jcboe.otpreauthorization.repo.MessageRepo;
import com.jcboe.otpreauthorization.utilities.Constant;

/**
 * 
 * 
 * Date: 26-May-2023 Class: MessageServiceImpl.java Purpose:fetch the message
 * details
 * 
 *
 */

@Service
public class MessageServiceImpl implements IMessageService {
	private MessageRepo messageRepo;

	@Autowired
	public MessageServiceImpl(final MessageRepo messageRepo) {
		this.messageRepo = messageRepo;
	}

	public MessageServiceImpl() {

	}

	/*
	 * 
	 * Date: 26-May-2023 Method: getMessage Purpose:fetch message details
	 *
	 */

	@Override
	public void getMessage(String apiRef) {
		try {
			List<Message> messgaes = messageRepo.getMessages(apiRef);
			LinkedHashMap<String, String> msgMap = new LinkedHashMap<String, String>();

			messgaes.forEach(msg -> msgMap.put(msg.getMessageRef(), msg.getMessageText()));

			Constant.setMessageMap(msgMap);

		} catch (SQLException e) {
			throw new OTPreAuthorizationException(e.getMessage(), "Database access error", e);
		}

	}

}

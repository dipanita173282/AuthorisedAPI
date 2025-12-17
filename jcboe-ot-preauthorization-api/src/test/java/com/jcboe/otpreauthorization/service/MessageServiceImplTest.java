package com.jcboe.otpreauthorization.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.jcboe.otpreauthorization.exception.OTPreAuthorizationException;
import com.jcboe.otpreauthorization.model.response.Message;
import com.jcboe.otpreauthorization.repo.MessageRepo;
import com.jcboe.otpreauthorization.utilities.Constant;

@ExtendWith(MockitoExtension.class)
class MessageServiceImplTest {

    @Mock
    private MessageRepo messageRepo;

    @InjectMocks
    private MessageServiceImpl messageService;

    @BeforeEach
    void resetConstant() {
        Constant.setMessageMap(new LinkedHashMap<>());
    }

    @Test
    void testGetMessage() throws SQLException {
        messageService = new MessageServiceImpl(messageRepo);

        List<Message> messages = new ArrayList<>();
        Message msg = new Message(101, "TSE", "MNG", "Manage time sheet", "STR");
        messages.add(msg);

        when(messageRepo.getMessages(null)).thenReturn(messages);

        messageService.getMessage(null);

        assertEquals("Manage time sheet",
                Constant.getMessageMap().get("MNG"));
    }

    @Test
    void testGetMessageException() throws SQLException {
        messageService = new MessageServiceImpl(messageRepo);

        when(messageRepo.getMessages(null)).thenThrow(SQLException.class);

        assertThrows(OTPreAuthorizationException.class, () -> {
            messageService.getMessage(null);
        });
    }
}

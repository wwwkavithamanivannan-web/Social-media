package com.ranjith.service;

import java.util.List;

import com.ranjith.models.Chat;
import com.ranjith.models.Message;
import com.ranjith.models.User;

public interface MessageService {
	
	public Message createMessage(User user,Integer chatId,Message req) throws Exception;
	public List<Message> findChatsMessages(Integer chatId) throws Exception;

}

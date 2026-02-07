package com.ranjith.service;

import java.util.List;

import com.ranjith.models.Chat;
import com.ranjith.models.User;

public interface ChatService {
	
	public Chat createChat(User reqUser,User user2);
	
	public Chat findChatById(Integer chatId) throws Exception;
	
	public List<Chat> findUsersChat(Integer userId);

}

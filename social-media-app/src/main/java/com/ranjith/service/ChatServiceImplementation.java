package com.ranjith.service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ranjith.models.Chat;
import com.ranjith.models.User;
import com.ranjith.repository.ChatRepository;

@Service
public class ChatServiceImplementation implements ChatService
{

	@Autowired
	private ChatRepository chatRepository;
	
	
	@Override
	public Chat createChat(User reqUser, User user2) {
		Chat isExit=chatRepository.findChatByUsersId(user2, reqUser);
		
		if(isExit!=null) {
			return isExit;
		}
		Chat chat=new Chat();
		chat.getUsers().add(user2);
		chat.getUsers().add(reqUser);
		chat.setTimestamp(LocalDateTime.now());
		return chatRepository.save(chat);
	}

	@Override
	public Chat findChatById(Integer chatId) throws Exception {
		Optional<Chat> chat=chatRepository.findById(chatId);
		
		if(chat.isEmpty()) {
			throw new Exception("Chat not found with chat id "+chatId);
		}
		return chat.get();
	}

	@Override
	public List<Chat> findUsersChat(Integer userId) {
		return chatRepository.findByUsersId(userId);
	}

}

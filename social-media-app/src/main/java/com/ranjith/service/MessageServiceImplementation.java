package com.ranjith.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ranjith.models.Chat;
import com.ranjith.models.Message;
import com.ranjith.models.User;
import com.ranjith.repository.ChatRepository;
import com.ranjith.repository.MessageRepository;

@Service
public class MessageServiceImplementation implements MessageService{

	
	@Autowired
	private MessageRepository messageRepository;
	
	@Autowired
	private ChatService chatService;
	
	@Autowired
	private ChatRepository chatRepository;
	
	@Override
	public Message createMessage(User user, Integer chatId, Message req) throws Exception {
		Message message=new Message();
		Chat chat=chatService.findChatById(chatId);
		
		message.setChat(chat);
		message.setContent(req.getContent());
		message.setImage(req.getImage());
		message.setUser(user);
		message.setTimestamp(LocalDateTime.now());
		Message savedmsgs=messageRepository.save(message);
		chat.getMessages().add(savedmsgs);
		chatRepository.save(chat);
		return savedmsgs;
	}

	@Override
	public List<Message> findChatsMessages(Integer chatId) throws Exception {
		Chat chat=chatService.findChatById(chatId);
		return messageRepository.findByChatId(chatId);
	}

}

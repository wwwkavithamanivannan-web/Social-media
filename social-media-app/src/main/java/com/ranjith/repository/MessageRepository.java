package com.ranjith.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ranjith.models.Message;

public interface MessageRepository extends JpaRepository<Message,Integer>{

	public List<Message> findByChatId(Integer chatId);
}

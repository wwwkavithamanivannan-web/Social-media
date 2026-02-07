package com.ranjith.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ranjith.models.Reels;
import com.ranjith.models.User;
import com.ranjith.repository.ReelsRepository;

@Service
public class ReelsServiceImplementation  implements ReelsService{
	
	@Autowired
	private ReelsRepository reelsRepository;
	
	@Autowired
	private UserService userService;

	@Override
	public Reels createReel(Reels reel, User user) {
		Reels createreel=new Reels();
		createreel.setTitle(reel.getTitle());
		createreel.setUser(reel.getUser());
		createreel.setVideo(reel.getVideo());
		
		return reelsRepository.save(createreel);
	}

	@Override
	public List<Reels> findAllReels() {
		// TODO Auto-generated method stub
		return reelsRepository.findAll();
	}

	@Override
	public List<Reels> findUsersReels(Integer userId) throws Exception {
		userService.findUserById(userId);
		return reelsRepository.findByUserId(userId);
	}

	

}

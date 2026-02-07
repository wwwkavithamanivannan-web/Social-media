package com.ranjith.service;

import java.util.List;

import com.ranjith.models.Reels;
import com.ranjith.models.User;

public interface ReelsService {

	public Reels createReel(Reels reel,User user);
	
	public List<Reels> findAllReels();
	
	public List<Reels> findUsersReels(Integer userId) throws Exception;
}

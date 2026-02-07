package com.ranjith.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.ranjith.models.Reels;
import com.ranjith.models.User;
import com.ranjith.service.ReelsService;
import com.ranjith.service.UserService;

@RestController
public class ReelsController {

	@Autowired
	private ReelsService reelsService;
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/api/reels")
	public Reels createReels(@RequestBody Reels reel,@RequestHeader("Authorization") String jwt) {
		User requser=userService.finduserByJwt(jwt);
		Reels createreels=reelsService.createReel(reel, requser);
		return createreels;
		
	}
	
	@GetMapping("/api/reels")
	public List<Reels> findAllReels() {
		return reelsService.findAllReels();
		
	}
	
	@GetMapping("/api/reels/user/{userId}")
	public List<Reels> findUserReels(@PathVariable Integer userId) throws Exception {
		return reelsService.findUsersReels(userId);
		
	}
}

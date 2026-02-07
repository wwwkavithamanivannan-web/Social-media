package com.ranjith.controller;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ranjith.exceptions.UserException;
import com.ranjith.models.User;
import com.ranjith.repository.UserRepository;
import com.ranjith.service.UserService;

@RestController
public class UserController {
	
	@Autowired
	UserRepository userRepository;
	
	
	@Autowired
	UserService userService;
	
	@PostMapping("/users")
	public User createUser(@RequestBody User user) {
		
		User savedUser=userService.registerUser(user);
		return savedUser;
	}
	
	@GetMapping("/api/users")
	public List<User> getUsers() {
		
		List<User> users=userRepository.findAll();
		return users;
		
	}
	
	@GetMapping("/api/users/{userId}")
	public User getUsersById(@PathVariable("userId") Integer id) throws UserException {
		User user=userService.findUserById(id);
		return user;
		
	}
	
	
	
	@PutMapping("/api/users")
	public User updateUser(@RequestHeader("Authorization") String jwt,@RequestBody User user) throws UserException {
		User reqUser=userService.finduserByJwt(jwt);
		User user1=userService.updateuser(user, reqUser.getId());
		return user1;
		
	}
	
//	@DeleteMapping("/users/{userId}")
//	public String deleteUser(@PathVariable("userId") Integer userId) throws Exception {
//		Optional<User> user1=userRepository.findById(userId);
//		
//		if(user1.isEmpty()) {
//			throw new Exception("User not exist with userId "+userId);
//		}
//		
//		userRepository.delete(user1.get());
//		
//		return "User deleted successfully with id of "+userId;
//		
//	}
	
	@PutMapping("/api/users/follow/{userId2}")
	public User followUserHandler(@RequestHeader("Authorization") String jwt,@PathVariable Integer userId2) throws UserException {
		User reqUser=userService.finduserByJwt(jwt);
		User user1=userService.followUser(reqUser.getId(), userId2);
		return user1;
	}
	
	@GetMapping("/api/user/search")
	public List<User> searchUser(@RequestParam("query") String query){
		List<User> users=userService.searchUser(query);
		return users;
	}
	
	
	@GetMapping("/api/users/profile")
	public User getUserFromToken(@RequestHeader("Authorization") String jwt) {
		
		System.out.print("jwt----- "+jwt);
		User user=userService.finduserByJwt(jwt);
		user.setPassword(null);
		
		return user;
	}
}

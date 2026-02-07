package com.ranjith.service;

import java.util.List;

import com.ranjith.exceptions.UserException;
import com.ranjith.models.User;

public interface UserService {
	
	public User registerUser(User user);
	
	public User findUserById(Integer userId) throws UserException;
	
	public User findUserByEmail(String email);
	
	public User followUser(Integer userId1,Integer userId2) throws UserException;
	
	public User updateuser(User user,Integer userId) throws UserException;
	
	public List<User> searchUser(String query); 

	public User finduserByJwt(String jwt);
}

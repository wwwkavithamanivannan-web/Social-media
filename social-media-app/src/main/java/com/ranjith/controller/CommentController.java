package com.ranjith.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import com.ranjith.models.Comment;
import com.ranjith.models.User;
import com.ranjith.service.CommentService;
import com.ranjith.service.UserService;

@RestController
public class CommentController {
	
	@Autowired
	private CommentService commentService;
	
	@Autowired
	private UserService userService;
	
	@PostMapping("/api/comments/post/{postId}")
	public Comment createComment(@RequestBody Comment comment,@RequestHeader("Authorization") String jwt,@PathVariable("postId") Integer postId) throws Exception {
		User user=userService.finduserByJwt(jwt);
		Comment comment1=commentService.createComment(comment, postId, user.getId());
		return comment1;
		
	}
	
	@PutMapping("/api/comments/like/{commentId}")
	public Comment likeComment(@RequestHeader("Authorization") String jwt,@PathVariable Integer commentId) throws Exception {
		User user=userService.finduserByJwt(jwt);
		Comment comment1=commentService.likeComment(commentId, user.getId());
		return comment1;
		
	}

}

package com.Instagram.instagram_api.controller;


import com.Instagram.instagram_api.Service.CommentService;
import com.Instagram.instagram_api.Service.UserService;
import com.Instagram.instagram_api.exceptions.CommentException;
import com.Instagram.instagram_api.exceptions.PostException;
import com.Instagram.instagram_api.exceptions.UserException;
import com.Instagram.instagram_api.modal.Comment;
import com.Instagram.instagram_api.modal.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;
    @Autowired
    private UserService userService;



    @PostMapping("/create/{postId}")
    public ResponseEntity<Comment> createCommentHandler(
            @RequestBody Comment comment,
            @PathVariable Integer postId,
            @RequestHeader("Authorization") String token
    ) throws UserException, PostException {

        // logged in user from JWT token
        User user = userService.findUserProfile(token);

        // pass postId and userId to service
        Comment createdComment =
                commentService.createComment(comment, postId, user.getId());

        System.out.println("createdComment ------ " + createdComment);

        return new ResponseEntity<>(createdComment, HttpStatus.OK);
    }



    @PutMapping("/like/{commentId}")
    public ResponseEntity<Comment> likeCommentHandler(@RequestHeader ("Authorization") String token,@PathVariable Integer commentId) throws UserException, CommentException {


        User user = userService.findUserProfile(token);
        Comment comment = commentService.likeComment(commentId, user.getId());

        return new ResponseEntity<Comment>(comment,HttpStatus.OK);

    }



    @PutMapping("/unlike/{commentId}")
    public ResponseEntity<Comment> unlikeCommentHandler(@RequestHeader ("Authorization") String token,@PathVariable Integer commentId) throws UserException, CommentException {


        User user = userService.findUserProfile(token);
        Comment comment = commentService.unlikeComment(commentId, user.getId());

        return new ResponseEntity<Comment>(comment,HttpStatus.OK);

    }



}

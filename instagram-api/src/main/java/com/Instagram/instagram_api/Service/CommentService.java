package com.Instagram.instagram_api.Service;

import com.Instagram.instagram_api.exceptions.CommentException;
import com.Instagram.instagram_api.exceptions.PostException;
import com.Instagram.instagram_api.exceptions.UserException;
import com.Instagram.instagram_api.modal.Comment;

public interface CommentService {

    Comment createComment(Comment comment, Integer userId, Integer postId)
            throws UserException, PostException;

    Comment findCommentById(Integer commentId)
            throws CommentException;

    Comment likeComment(Integer commentId, Integer userId)
            throws CommentException, UserException;

    Comment unlikeComment(Integer commentId, Integer userId)
            throws CommentException, UserException;

}

package com.Instagram.instagram_api.Service;

import com.Instagram.instagram_api.exceptions.PostException;
import com.Instagram.instagram_api.exceptions.UserException;
import com.Instagram.instagram_api.modal.Post;
import com.Instagram.instagram_api.modal.User;
import jdk.jshell.spi.ExecutionControl;

import java.util.List;

public interface PostService {

    public Post createPost (Post post,Integer userId) throws UserException;

    public String deletePost(Integer postId,Integer userId) throws UserException, PostException;

    public List<Post> findPostByUserId(Integer userId) throws UserException;

    public Post findPostById(Integer postId) throws PostException;

    public List<Post> findAllPostByUserIds(List<Integer> userIds) throws PostException, UserException;

    public String savedPost(Integer postId,Integer userId) throws PostException, UserException;

    public String unsavedPost(Integer postId,Integer userId) throws PostException, UserException;

    public Post likePost(Integer postId,Integer userId)throws PostException, UserException;

    public Post unlikePost(Integer postId,Integer userId) throws PostException, UserException;

}

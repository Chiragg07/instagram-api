package com.Instagram.instagram_api.Service;

import com.Instagram.instagram_api.exceptions.StoryException;
import com.Instagram.instagram_api.exceptions.UserException;
import com.Instagram.instagram_api.modal.Story;

import java.util.List;

public interface StoryService {

   public Story createStory(Story story,Integer UserId) throws UserException;

   public List<Story> findStoryByUserId(Integer UserId) throws UserException, StoryException;



}

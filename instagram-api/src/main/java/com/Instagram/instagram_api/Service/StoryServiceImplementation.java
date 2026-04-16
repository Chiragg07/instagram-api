package com.Instagram.instagram_api.Service;

import com.Instagram.instagram_api.dto.UserDto;
import com.Instagram.instagram_api.exceptions.StoryException;
import com.Instagram.instagram_api.exceptions.UserException;
import com.Instagram.instagram_api.modal.Story;
import com.Instagram.instagram_api.modal.User;
import com.Instagram.instagram_api.repository.StoryRepository;
import com.Instagram.instagram_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StoryServiceImplementation implements StoryService {

    @Autowired
    private StoryRepository storyRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    public Story createStory(Story story,Integer userId) throws UserException {

        User user = userService.findUserById(userId);

        UserDto userDto = new UserDto();

        userDto.setEmail(user.getEmail());

        userDto.setId(user.getId());

        userDto.setUsername(user.getUsername());

        userDto.setUserImage(user.getUserImage());

        story.setUser(userDto);

        story.setTimestamp(LocalDateTime.now());

        user.getStories().add(story);

        return storyRepository.save(story);
    }




    public List<Story> findStoryByUserId(Integer userId) throws UserException, StoryException {
        User user=userService.findUserById(userId);

        List<Story> stories = user.getStories();

        if(stories.size()==0){
            throw new StoryException("this story doesn't have a story");
        }

        return stories;

    }


}

package com.Instagram.instagram_api.Service;

import com.Instagram.instagram_api.dto.UserDto;
import com.Instagram.instagram_api.exceptions.PostException;
import com.Instagram.instagram_api.exceptions.UserException;
import com.Instagram.instagram_api.modal.Post;
import com.Instagram.instagram_api.modal.User;
import com.Instagram.instagram_api.repository.PostRepository;
import com.Instagram.instagram_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PostServiceImplementation implements PostService{


    @Autowired
    private PostRepository postRepository;

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;




    @Override
    public Post createPost(Post post,Integer userId) throws UserException {

        User user = userService.findUserById(userId);

        UserDto userDto = new UserDto();
        userDto.setEmail(user.getEmail());
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setUserImage(user.getUserImage());
        userDto.setUsername(user.getUsername());


        post.setUser(userDto);

        post.setCreatedAt(LocalDateTime.now());


        Post createdPost = postRepository.save(post);
        return createdPost;

    }

    @Override
    public String deletePost(Integer postId, Integer userId) throws UserException, PostException {

        Post post = findPostById(postId);

        User user = userService.findUserById(userId);

        if(post.getUser().getId().equals(user.getId())){
            postRepository.deleteById(post.getId());
            return "Post Deleted Successfully!";
        }

        throw new PostException("you cant delete other users post!");
    }

    @Override
    public List<Post> findPostByUserId(Integer userId) throws UserException {

        List<Post> posts = postRepository.findByUserId(userId);

        if(posts.size()==0){
            throw new UserException("this user does not have any post");
        }


        return posts;
    }

    @Override
    public Post findPostById(Integer postId) throws PostException {

        Optional<Post> opt = postRepository.findById(postId);

        if(opt.isPresent()){
            return opt.get();
        }

        throw new PostException("post not found with id"+postId);



    }

    @Override
    public List<Post> findAllPostByUserIds(List<Integer> userIds) throws PostException, UserException {

        List<Post> posts= postRepository.findAllPostByUserIds(userIds);

        if(posts.size()==0){
            throw new PostException("No Post Available");
        }

        return posts;
    }

    @Override
    public String savedPost(Integer postId, Integer userId) throws PostException, UserException {

        Post post = findPostById(postId);

        User user = userService.findUserById(userId);

        if(!user.getSavedPost().contains(post)){
            user.getSavedPost().add(post);
            userRepository.save(user);
        }

        return "Post saved successfully!";
    }

    @Override
    public String unsavedPost(Integer postId, Integer userId) throws PostException, UserException {


        Post post = findPostById(postId);

        User user = userService.findUserById(userId);

        if(user.getSavedPost().contains(post)){
            user.getSavedPost().remove(post);
            userRepository.save(user);
        }


        return "Post Removed Successfully!";
    }

    @Override
    public Post likePost(Integer postId, Integer userId) throws PostException, UserException {

        Post post = findPostById(postId);
        User user = userService.findUserById(userId);

        UserDto userDto = new UserDto();

        userDto.setEmail(user.getEmail());
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setUserImage(user.getUserImage());
        userDto.setUsername(user.getUsername());

        post.getLikedByUsers().add(userDto);



        return postRepository.save(post);
    }

    @Override
    public Post unlikePost(Integer postId, Integer userId) throws PostException, UserException {

        Post post = findPostById(postId);
        User user = userService.findUserById(userId);

        UserDto userDto = new UserDto();

        userDto.setEmail(user.getEmail());
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setUserImage(user.getUserImage());
        userDto.setUsername(user.getUsername());

        post.getLikedByUsers().remove(userDto);




        return null;
    }
}

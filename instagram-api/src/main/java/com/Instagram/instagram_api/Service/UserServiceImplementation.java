package com.Instagram.instagram_api.Service;

import com.Instagram.instagram_api.dto.UserDto;
import com.Instagram.instagram_api.exceptions.UserException;
import com.Instagram.instagram_api.modal.User;
import com.Instagram.instagram_api.repository.UserRepository;
import com.Instagram.instagram_api.security.JwtTokenClaims;
import com.Instagram.instagram_api.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;



    // ================= REGISTER USER =================
    @Override
    public User registerUser(User user) throws UserException {

        if (user.getEmail() == null || user.getPassword() == null ||
                user.getUsername() == null || user.getName() == null) {
            throw new UserException("All fields are required");
        }

        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new UserException("Email already exists");
        }

        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new UserException("Username already taken");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // ================= FIND USER BY ID =================
    @Override
    public User findUserById(Integer userId) throws UserException {
        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new UserException("User not exist with id : " + userId));
    }

    // ================= FIND USER PROFILE =================
 /*   @Override
    public User findUserProfile(String token) throws UserException {
        Integer userId;
        try {
            userId = Integer.parseInt(token);
        } catch (Exception e) {
            throw new UserException("Invalid token");
        }
        return findUserById(userId);
    }*/


    @Override
    public User findUserProfile(String token) throws UserException {

        token = token.substring(7);


        JwtTokenClaims jwtTokenClaims = jwtTokenProvider.getClaimsFromToken(token);

        String email = jwtTokenClaims.getUsername();

        Optional<User> opt = userRepository.findByEmail(email);

        if(opt.isPresent()){
           /* return opt.get();*/


            User user = opt.get();
            return user;
        }

        throw new UserException("invalid token");

    }











    @Override
    public User findUserByUsername(String username) throws UserException {
        return userRepository.findByUsername(username)
                .orElseThrow(() ->
                        new UserException("User not found with username: " + username));
    }


    @Override
    public String followUser(Integer reqUserId, Integer followUserId) throws UserException {

        User reqUser = findUserById(reqUserId);
        User followUser = findUserById(followUserId);

        UserDto follower = new UserDto(
                reqUser.getId(),
                reqUser.getEmail(),
                reqUser.getUsername(),
                reqUser.getName(),
                reqUser.getImage()
        );

        UserDto following = new UserDto(
                followUser.getId(),
                followUser.getEmail(),
                followUser.getUsername(),
                followUser.getName(),
                followUser.getImage()
        );

        reqUser.getFollowing().add(follower);
        followUser.getFollower().add(follower);

        userRepository.save(reqUser);
        userRepository.save(followUser);

        return "You are following " + followUser.getUsername();
    }




    @Override
    public String unFollowUser(Integer reqUserId, Integer followUserId) throws UserException {

        User reqUser = findUserById(reqUserId);
        User followUser = findUserById(followUserId);

        UserDto follower = new UserDto();


        follower.setEmail(reqUser.getEmail());
        follower.setId(reqUser.getId());
        follower.setName(reqUser.getName());
        follower.setUserImage(reqUser.getUserImage());
        follower.setUsername(reqUser.getUsername());

        UserDto following = new UserDto();

        following.setEmail(followUser.getEmail());
        following.setId(reqUser.getId());
        following.setName(reqUser.getName());
        following.setUserImage(reqUser.getUserImage());
        following.setUsername(reqUser.getUsername());

        reqUser.getFollowing().remove(follower);

        followUser.getFollower().remove(follower);

        userRepository.save(reqUser);
        userRepository.save(followUser);

        return "You have unfollowed " + followUser.getUsername();
    }



    @Override
    public List<User> findUserByIds(List<Integer> userIds) throws UserException {

        if (userIds == null || userIds.isEmpty()) {
            throw new UserException("User id list cannot be empty");
        }

        return userRepository.findByIdIn(userIds);
    }



    @Override
    public List<User> searchUser(String query) throws UserException {

        List<User> users = userRepository.findByQuery(query);

        if (users.isEmpty()) {
            throw new UserException("User not found");
        }

        return users;
    }


    @Override
    public User updateUserDetails(User updateUser, User existingUser) throws UserException {

        if (updateUser.getEmail() != null)
            existingUser.setEmail(updateUser.getEmail());

        if (updateUser.getName() != null)
            existingUser.setName(updateUser.getName());

        if (updateUser.getUsername() != null)
            existingUser.setUsername(updateUser.getUsername());

        if (updateUser.getImage() != null)
            existingUser.setImage(updateUser.getImage());

        if (updateUser.getGender() != null)
            existingUser.setGender(updateUser.getGender());

        if (updateUser.getMobile() != null)
            existingUser.setMobile(updateUser.getMobile());
        if (updateUser.getBio() != null)
            existingUser.setBio(updateUser.getBio());


        return userRepository.save(existingUser);
    }
}

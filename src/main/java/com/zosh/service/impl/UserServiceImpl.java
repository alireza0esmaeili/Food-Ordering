package com.zosh.service.impl;

import com.zosh.entity.User;
import com.zosh.exceptions.InvalidCredentialsException;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.UserRepository;
import com.zosh.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;


    @Override
    public User getLoggedInUser() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        if (email == null) throw new InvalidCredentialsException("invalid token");

        return checkUserExist(email);
    }

    @Override
    public User findUserByEmail(String email) {

        return checkUserExist(email);
    }

    private User checkUserExist(String email){

        User user = userRepository.findByEmail(email);
        if (user == null) throw new NotFoundException("user not exist");
        return user;
    }

}

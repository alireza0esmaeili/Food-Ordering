package com.zosh.service;

import com.zosh.entity.User;

public interface UserService {

    User getLoggedInUser();

    User findUserByEmail(String email);
}

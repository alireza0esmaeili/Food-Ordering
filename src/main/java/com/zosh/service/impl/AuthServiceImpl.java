package com.zosh.service.impl;

import com.zosh.dto.AuthResponse;
import com.zosh.dto.LoginRequest;
import com.zosh.dto.RegisterRequest;
import com.zosh.entity.Cart;
import com.zosh.entity.User;
import com.zosh.entity.UserRole;
import com.zosh.exceptions.AlreadyExistException;
import com.zosh.exceptions.InvalidCredentialsException;
import com.zosh.exceptions.NotFoundException;
import com.zosh.repository.CartRepository;
import com.zosh.repository.UserRepository;
import com.zosh.security.CustomUserDetailsService;
import com.zosh.security.JwtUtils;
import com.zosh.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private CartRepository cartRepository;


    @Override
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsUserByEmail(request.getEmail())){
            throw new AlreadyExistException("email already exist");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setFullName(request.getFullName());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(UserRole.CUSTOMER);

        userRepository.save(user);

        Cart cart = new Cart();
        cart.setCustomer(user);
        cartRepository.save(cart);

        String jwt = authenticate(request.getEmail(), request.getPassword());

        AuthResponse response = new AuthResponse();
        response.setJwt(jwt);
        response.setMessage("registered successfully");
        response.setRole(user.getRole().name());
        return response;
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail());
        if (user == null) throw new NotFoundException("user not exist");

        String jwt = authenticate(request.getEmail(), request.getPassword());


        AuthResponse response = new AuthResponse();
        response.setJwt(jwt);
        response.setMessage("logged in successfully");
        response.setRole(user.getRole().name());
        return response;
    }



    private String authenticate(String email, String password){

        Authentication authentication = new UsernamePasswordAuthenticationToken(email, password);
        SecurityContextHolder.getContext().setAuthentication(authentication);

        UserDetails userDetails = customUserDetailsService.loadUserByUsername(email);

        if (!passwordEncoder.matches(password, userDetails.getPassword())){
            throw new InvalidCredentialsException("password not match");
        }

        return jwtUtils.generateToken(userDetails);
    }

}

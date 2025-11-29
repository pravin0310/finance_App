package org.com.financeapp.controller;

import org.com.financeapp.dto.SignupRequestDto;
import org.com.financeapp.dto.UserDto;
import org.com.financeapp.models.User;
import org.com.financeapp.service.AuthService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authservice;

    AuthController(AuthService authService){
        this.authservice = authService;
    }

    @PostMapping("/signup")
    public UserDto Signup(@RequestBody SignupRequestDto  signupRequestDto) {
        User userResponse = authservice.signup(signupRequestDto.getName(),signupRequestDto.getEmail(),signupRequestDto.getPassword());
        return mapToDto(userResponse);
    }
    public UserDto mapToDto(User user){
        UserDto userDto = new UserDto();
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setPassword(user.getPassword());

        return userDto;
    }
}

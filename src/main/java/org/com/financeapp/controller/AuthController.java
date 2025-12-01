package org.com.financeapp.controller;

import org.com.financeapp.dto.LoginRequestDto;
import org.com.financeapp.dto.SignupRequestDto;
import org.com.financeapp.dto.UserDto;
import org.com.financeapp.exception.NotFoundUserException;
import org.com.financeapp.exception.PasswordNotMatchingException;
import org.com.financeapp.exception.UserExistException;
import org.com.financeapp.models.User;
import org.com.financeapp.service.AuthService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.util.Pair;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authservice;
    private static final Logger logger = LoggerFactory.getLogger(AuthController.class);

    AuthController(AuthService authService){
        this.authservice = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<Map<String,Object>> Signup(@RequestBody SignupRequestDto  signupRequestDto) {
        Map<String, Object> response = new HashMap<>();
        try{
            User userResponse = authservice.signup(signupRequestDto.getName(),signupRequestDto.getEmail(),signupRequestDto.getPassword());
            response.put("User",mapToDtoList(userResponse));
//            logger.info("User signed up successfully: {}", signupRequestDto.getEmail());
            response.put("Messgae","User signed up successfully");
        }catch(UserExistException e){
            response.put("message", "User with this email already exists. Please use a different email.");
//            logger.error("User with this email already exists. Please use a different email", e);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }catch (Exception e) {
            // Handle any other unexpected exceptions
            response.put("message", "An error occurred. Please try again later.");
//            logger.error("Unexpected error during signup", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
        return ResponseEntity.ok(response);
    }
    @PostMapping("/login")
    public ResponseEntity<Map<String,Object>> Login(@RequestBody LoginRequestDto loginrequestDto) {
        Map<String, Object> response = new HashMap<>();
        try{
            Pair<User,String> userWithToken= authservice.login(loginrequestDto.getEmail(),loginrequestDto.getPassword());
            UserDto userDto  = mapToDtoList(userWithToken.getFirst());
            String userToken = userWithToken.getSecond();

            response.put("user",userDto);
            response.put("token",userToken);

            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch(NotFoundUserException | PasswordNotMatchingException e){
            response.put("message", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }catch (Exception e) {
            response.put("message", "An error occurred. Please try again later.");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }

    }
    public UserDto mapToDtoList(User user){
        UserDto userDto = new UserDto();
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
//        userDto.setPassword(user.getPassword());

        return userDto;
    }
}

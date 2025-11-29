package org.com.financeapp.service;

import org.com.financeapp.exception.UserExistException;
import org.com.financeapp.models.User;
import org.com.financeapp.repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepo userrepo;

    public User signup(String name,String email,String password){
        Optional<User> userOptional = userrepo.findByEmailEquals(email);
        if(userOptional.isPresent()){
            throw new UserExistException("User already exists");
        }

        User user = new User();
        user.setName(name);
        user.setPassword(password);
        user.setEmail(email);
        return userrepo.save(user);
    }
}

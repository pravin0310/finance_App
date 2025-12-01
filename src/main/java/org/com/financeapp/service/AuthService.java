package org.com.financeapp.service;

import org.com.financeapp.config.JwtUtils;
import org.com.financeapp.exception.NotFoundUserException;
import org.com.financeapp.exception.PasswordNotMatchingException;
import org.com.financeapp.exception.UserExistException;
import org.com.financeapp.models.User;
import org.com.financeapp.models.UserToken;
import org.com.financeapp.repository.UserRepo;
import org.com.financeapp.repository.UserTokenRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.util.Pair;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private UserRepo userrepo;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private UserTokenRepo userTokenRepo;

    public User signup(String name,String email,String password){
        Optional<User> userOptional = userrepo.findByEmailEquals(email);
        if(userOptional.isPresent()){
            throw new UserExistException("User already exists");
        }

        User user = new User();
        user.setName(name);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        return userrepo.save(user);
    }
    public Pair<User,String> login(String email, String password){
        Optional<User> userOptional = userrepo.findByEmailEquals(email);

        if(userOptional.isEmpty()) {
            throw new NotFoundUserException("User not found");
        }

        User user = userOptional.get();
        String storedPassword = user.getPassword();

        if (!passwordEncoder.matches(password, storedPassword)) {
            throw new PasswordNotMatchingException("Incorrect password");
        }

        String token = jwtUtils.generateToken(user.getEmail());

        // Create new token row
        UserToken usertoken = new UserToken();
        usertoken.setToken(token);
        usertoken.setUser(user);
        usertoken.setDeviceType("WEB"); // optional
        usertoken.setActive(true);

        userTokenRepo.save(usertoken);

        return Pair.of(userOptional.get(), token);
    }
}

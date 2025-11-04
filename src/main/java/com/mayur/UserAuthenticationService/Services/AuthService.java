package com.mayur.UserAuthenticationService.Services;

import com.mayur.UserAuthenticationService.exceptions.PasswordMismatch;
import com.mayur.UserAuthenticationService.exceptions.UserExistException;
import com.mayur.UserAuthenticationService.exceptions.UserNotFound;
import com.mayur.UserAuthenticationService.models.Status;
import com.mayur.UserAuthenticationService.models.User;
import com.mayur.UserAuthenticationService.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
public class AuthService implements IAuthService {

    @Autowired
    private BCryptPasswordEncoder passwordEncoder ;

    @Autowired
    private UserRepository userRepository;

    @Override
    public User signUp(String username, String password, String email, String phone, String name) {
        Optional<User> userOptional = userRepository.findByEmail(email);
        if (userOptional.isPresent()) {
            throw new UserExistException("User already exists");
        }
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setEmail(email);
        user.setPhone(phone);
        user.setName(name);
        user.setStatus(Status.ACTIVE);
        user.setCreatedAt(new Date());
        user.setUpdatedAt(new Date());

        return userRepository.save(user);
    }

    @Override
    public User login(String username, String password) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (!userOptional.isPresent()) {
            throw new UserNotFound("User not found");
        }
        User user = userOptional.get();
        passwordEncoder.matches(password, user.getPassword());
        if (passwordEncoder.matches(password, user.getPassword())) {
            return user;
        } else {
            throw new PasswordMismatch("Invalid credentials");
        }

    }
}

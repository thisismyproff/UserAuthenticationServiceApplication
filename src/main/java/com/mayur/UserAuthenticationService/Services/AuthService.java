package com.mayur.UserAuthenticationService.Services;

import com.mayur.UserAuthenticationService.exceptions.PasswordMismatch;
import com.mayur.UserAuthenticationService.exceptions.UserExistException;
import com.mayur.UserAuthenticationService.exceptions.UserNotFound;
import com.mayur.UserAuthenticationService.models.Role;
import com.mayur.UserAuthenticationService.models.Sessions;
import com.mayur.UserAuthenticationService.models.Status;
import com.mayur.UserAuthenticationService.models.User;
import com.mayur.UserAuthenticationService.repos.SessionsRepo;
import com.mayur.UserAuthenticationService.repos.UserRepository;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.MacAlgorithm;
import org.antlr.v4.runtime.misc.Pair;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.*;

@Service
public class AuthService implements IAuthService {

    @Autowired
    private BCryptPasswordEncoder passwordEncoder ;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SessionsRepo sessionsRepo;

    @Autowired
    private SecretKey secretKey;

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
    public Pair<User,String> login(String username, String password) {
        Optional<User> userOptional = userRepository.findByUsername(username);
        if (userOptional.isEmpty()) {
            throw new UserNotFound("User not found");
        }
        User user = userOptional.get();
        passwordEncoder.matches(password, user.getPassword());
        if (passwordEncoder.matches(password, user.getPassword())) {
//            byte[] content = (user.getUsername() + ":" + user.getPassword()).getBytes(StandardCharsets.UTF_8);

            Map<String, Object> claims = new HashMap<>();
            claims.put("user_id", user.getId());
            claims.put("issued_by", "AuthService");
            long currentTimeMillis = System.currentTimeMillis();
            claims.put("iat", currentTimeMillis );
            claims.put("exp", (currentTimeMillis + 3600000) );
            claims.put("roles", user.getRoles());

            String token = Jwts.builder().claims(claims).signWith(secretKey).compact();

            Sessions sessions = new Sessions();
            sessions.setUser(user);
            sessions.setToken(token);
            sessions.setStatus(Status.ACTIVE);
            sessionsRepo.save(sessions);

            return new Pair<>(user, token);
        } else {
            throw new PasswordMismatch("Invalid credentials");
        }

    }

    public Boolean validateToken(String token,Long userId) {
        Optional<Sessions> sessionsOptional =
                sessionsRepo.findByTokenAndUser_Id(token,userId);

        if (sessionsOptional.isEmpty()) {
            return false;
        }

        if(sessionsOptional.get().getStatus().equals(Status.INACTIVE)) {
            return  false;
        }

        JwtParser jwtParser = Jwts.parser().verifyWith(secretKey).build();
        Claims claims = jwtParser.parseSignedClaims(token).getPayload();
        long expiry = (long) claims.get("exp");
        long current = System.currentTimeMillis();
        List< Role> roles = (List<Role>) claims.get("roles");

        if(expiry<current){
            Sessions sessions = sessionsOptional.get();
            sessions.setStatus(Status.INACTIVE);
            sessionsRepo.save(sessions);
            return false;
        }

        return true;

    }

}

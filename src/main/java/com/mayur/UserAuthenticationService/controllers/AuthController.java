package com.mayur.UserAuthenticationService.controllers;

import com.mayur.UserAuthenticationService.Services.IAuthService;
import com.mayur.UserAuthenticationService.dto.LoginRequestDTO;
import com.mayur.UserAuthenticationService.dto.SignUpDTO;
import com.mayur.UserAuthenticationService.dto.UserDTO;
import com.mayur.UserAuthenticationService.exceptions.PasswordMismatch;
import com.mayur.UserAuthenticationService.exceptions.UserExistException;
import com.mayur.UserAuthenticationService.exceptions.UserNotFound;
import com.mayur.UserAuthenticationService.models.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private IAuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<UserDTO> signup(@RequestBody SignUpDTO signUpDTO) {
        try {
            User user = authService.signUp(
                    signUpDTO.getUsername(),
                    signUpDTO.getPassword(),
                    signUpDTO.getEmail(),
                    signUpDTO.getPhone(),
                    signUpDTO.getName()
            );
            return new ResponseEntity<>(getUserDTO(user),HttpStatus.CREATED);
        } catch (UserExistException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<UserDTO> login(@RequestBody LoginRequestDTO loginRequestDTO) {
        try{
            User user = authService.login(loginRequestDTO.getUsername(), loginRequestDTO.getPassword());
            return ResponseEntity.ok(getUserDTO(user));
        }catch (UserNotFound | PasswordMismatch e){
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    private UserDTO getUserDTO(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setUsername(user.getUsername());
        userDTO.setEmail(user.getEmail());
        userDTO.setPhone(user.getPhone());
        userDTO.setName(user.getName());
        return userDTO;
    }

}

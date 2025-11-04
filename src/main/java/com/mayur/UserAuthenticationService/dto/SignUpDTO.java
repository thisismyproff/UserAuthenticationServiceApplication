package com.mayur.UserAuthenticationService.dto;

import com.mayur.UserAuthenticationService.models.Role;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class SignUpDTO {
    String name;
    String username;
    String password;
    String email;
    String phone;

    List<Role> roles = new ArrayList<>();


}

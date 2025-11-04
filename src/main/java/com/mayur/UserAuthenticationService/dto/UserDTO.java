package com.mayur.UserAuthenticationService.dto;

import com.mayur.UserAuthenticationService.models.Role;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class UserDTO  {
    String username;
    String email;
    String name;
    String phone;
    List<Role> roles = new ArrayList<>();
}

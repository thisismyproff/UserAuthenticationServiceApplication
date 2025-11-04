package com.mayur.UserAuthenticationService.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
public class User extends BaseModel {
    String name;
    String username;
    String password;
    String email;
    String phone;

    @ManyToMany(cascade = CascadeType.ALL)
    List<Role> roles = new ArrayList<>();

}

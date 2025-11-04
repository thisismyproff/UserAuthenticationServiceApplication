package com.mayur.UserAuthenticationService.models;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class Role extends  BaseModel {
    String roleName;
    
}

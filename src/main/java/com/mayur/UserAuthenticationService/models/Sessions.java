package com.mayur.UserAuthenticationService.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Data
@Entity
public class Sessions extends BaseModel{
    String token;
    @ManyToOne(cascade = CascadeType.ALL)
    private User user;
}

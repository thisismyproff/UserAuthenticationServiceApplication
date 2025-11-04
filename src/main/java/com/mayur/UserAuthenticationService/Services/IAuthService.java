package com.mayur.UserAuthenticationService.Services;

import com.mayur.UserAuthenticationService.models.User;

public interface IAuthService {
    User signUp(String username, String password, String email, String phone, String name);

    User login(String username, String password);
}

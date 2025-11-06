package com.mayur.UserAuthenticationService.Services;

import com.mayur.UserAuthenticationService.models.User;
import org.antlr.v4.runtime.misc.Pair;

public interface IAuthService {
    User signUp(String username, String password, String email, String phone, String name);

    Pair<User,String> login(String username, String password);

    Boolean validateToken(String token , Long userId);
}

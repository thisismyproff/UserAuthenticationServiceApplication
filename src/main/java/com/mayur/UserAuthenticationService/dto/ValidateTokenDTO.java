package com.mayur.UserAuthenticationService.dto;

import lombok.Data;

@Data
public class ValidateTokenDTO {
    private Long userId;
    private String token;
}

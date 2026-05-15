package com.abbys.ows.data.user.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class TokenPair {
    private String accessToken;
    private String refreshToken;
}
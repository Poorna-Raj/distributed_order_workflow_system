package com.abbys.ows.service;

import com.abbys.ows.data.user.Role;
import com.abbys.ows.data.user.User;
import com.abbys.ows.data.user.UserRepository;
import com.abbys.ows.data.user.dto.LoginRequest;
import com.abbys.ows.data.user.dto.RefreshTokenRequest;
import com.abbys.ows.data.user.dto.RegisterRequest;
import com.abbys.ows.data.user.dto.TokenPair;
import com.abbys.ows.exception.DatabaseException;
import com.abbys.ows.exception.JwtValidationException;
import com.abbys.ows.exception.NotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AuthService {
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;

    public TokenPair login(LoginRequest req) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword())
        );
        SecurityContextHolder.getContext().setAuthentication(auth);
        return jwtService.generateTokenPair(auth);
    }

    public TokenPair register(RegisterRequest req){
        if (userRepo.existsByEmail(req.getEmail())) {
            throw new DatabaseException("Email already registered");
        }
        User user = User.builder()
                .password(passwordEncoder.encode(req.getPassword()))
                .role(this.stringToEnum(Role.class,req.getRole()))
                .email(req.getEmail())
                .name(req.getName())
                .build();
        userRepo.save(user);
        return this.login(new LoginRequest(user.getEmail(), req.getPassword()));
    }

    public TokenPair refreshToken(RefreshTokenRequest request) {
        String refreshToken = request.getRefreshToken();

        if (!jwtService.isRefreshToken(refreshToken)) {
            throw new JwtValidationException("Invalid Refresh Token");
        }

        String user = jwtService.extractUsernameFromToken(refreshToken);
        UserDetails userDetails = userDetailsService.loadUserByUsername(user);

        if (userDetails == null) {
            throw new NotFoundException("User not found");
        }

        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(userDetails, null,
                        userDetails.getAuthorities());

        String accessToken = jwtService.generateAccessToken(authenticationToken);
        return new TokenPair(accessToken, refreshToken);
    }

    private <T extends Enum<T>> T stringToEnum(Class<T> enumClass,String value) {
        if(value == null)
            throw new IllegalArgumentException("Invalid Value for " + enumClass.getCanonicalName());

        try{
            return Enum.valueOf(enumClass,value);
        } catch(IllegalArgumentException | NullPointerException e) {
            throw new IllegalArgumentException(e.getMessage());
        }
    }
}
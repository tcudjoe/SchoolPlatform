package org.tcudjoe.eduplatformbackend.iam.domain.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.tcudjoe.eduplatformbackend.iam.domain.model.enums.RoleEnum;
import org.tcudjoe.eduplatformbackend.iam.domain.repositories.UserRepository;
import org.tcudjoe.eduplatformbackend.iam.presentation.dtos.AuthRequest;
import org.tcudjoe.eduplatformbackend.iam.presentation.dtos.AuthResponse;
import org.tcudjoe.eduplatformbackend.iam.presentation.mappers.UserMapper;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final TokenService tokenService;
    private final UserMapper userMapper;
    private final UserDetailsService userDetailsService;

    public AuthResponse authenticate(AuthRequest authenticationRequest) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(), authenticationRequest.getPassword()));
        var user = userRepository.findByUsername(authenticationRequest.getUsername()).orElseThrow(() -> new UsernameNotFoundException("User not found"));

        Map<String, Object> extractClaims = new HashMap<>();
        extractClaims.put("roles", user.getRoles().stream()
                .map(RoleEnum::getAuthority)
                .toList());
        var jwtToken = jwtService.generateToken(extractClaims, user);

        var refreshToken = jwtService.generateRefreshToken(user);
        if (!"ADMIN".equals(user.getRole().name())) {
            tokenService.revokeAllUserTokens(user);
        }

        tokenService.saveUserToken(user, jwtToken.trim());

        return AuthResponse.builder()
                .accessToken(jwtToken)
                .refreshToken(refreshToken)
                .user(userMapper.userToUserDto(user))
                .build();
    }

    public Boolean isUserAuthenticated(String token) {
        UserDetails userDetails = userDetailsService.loadUserByUsername(jwtService.extractUsername(token));

        try {
            return tokenService.isTokenValid(token, userDetails);
        } catch (Exception exc) {
            log.info("User is not authenticated.");
            return false;
        }
    }


}

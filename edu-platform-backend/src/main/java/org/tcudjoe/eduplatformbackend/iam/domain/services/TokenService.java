package org.tcudjoe.eduplatformbackend.iam.domain.services;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.tcudjoe.eduplatformbackend.iam.domain.model.Token;
import org.tcudjoe.eduplatformbackend.iam.domain.model.User;
import org.tcudjoe.eduplatformbackend.iam.domain.model.enums.TokenType;
import org.tcudjoe.eduplatformbackend.iam.domain.repositories.TokenRepository;
import org.tcudjoe.eduplatformbackend.iam.domain.repositories.UserRepository;

import java.io.IOException;
import java.util.Date;

@Slf4j
@Service
@RequiredArgsConstructor
public class TokenService {
    private final JwtService jwtService;
    private final TokenRepository tokenRepository;
    private final UserRepository userRepository;
    private final UtilsService utilsService;

    public void saveUserToken(User user, String jwtToken) {
        var token = Token
                .builder()
                .user(user)
                .tokenString(jwtToken)
                .tokenType(TokenType.BEARER)
                .expired(false)
                .revoked(false)
                .build();

        tokenRepository.save(token);
    }

    public void revokeAllUserTokens(User user) {
        var validUserTokens = tokenRepository.findAllValidTokenByUser(user.getUserId());
        if (validUserTokens.isEmpty()) return;

        validUserTokens.forEach(token -> {
            token.setExpired(true);
            token.setRevoked(true);
        });

        tokenRepository.saveAll(validUserTokens);
    }

    public void refreshToken(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException {
        try {
            final String authHeader = httpServletRequest.getHeader(HttpHeaders.AUTHORIZATION);
            final String refreshToken;
            final String username;

            if (authHeader == null || !authHeader.startsWith("Bearer ")) return;

            refreshToken = authHeader.substring(7);
            username = jwtService.extractUsername(refreshToken);

            if (username != null) {
                var userByUsername = this.userRepository.findByUsername(username).orElseThrow();

                if (isTokenValid(refreshToken, userByUsername)) {
                    var accessToken = jwtService.generateToken(userByUsername);

                    if (!"ADMIN".contains(userByUsername.getRole().getAuthority())) {
                        revokeAllUserTokens(userByUsername);
                    }

                    saveUserToken(userByUsername, accessToken);
                    var authenticationResponse = AuthenticationResponse
                            .builder()
                            .accessToken(accessToken)
                            .refreshToken(refreshToken)
                            .build();
                    new ObjectMapper().writeValue(httpServletResponse.getOutputStream(), authenticationResponse);
                }
            }
        } catch (ExpiredJwtException eje) {
            utilsService.sendErrorMessageInResponse(httpServletResponse, "Refresh token is invalid.", HttpStatus.FORBIDDEN.value());
        }
    }

    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = jwtService.extractUsername(token);
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);

    }

    private boolean isTokenExpired(String token) {
        return extractTokenExpiration(token).before(new Date());
    }

    private Date extractTokenExpiration(String token) {
        return jwtService.extractClaim(token, Claims::getExpiration);
    }
}

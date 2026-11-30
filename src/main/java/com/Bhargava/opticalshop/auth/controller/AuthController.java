
package com.bhargava.opticalshop.auth.controller;

import com.bhargava.opticalshop.auth.service.IAuthService;
import com.bhargava.opticalshop.auth.dto.ChangePasswordRequest;
import com.bhargava.opticalshop.auth.dto.LoginRequest;
import com.bhargava.opticalshop.auth.dto.LoginResponse;
import com.bhargava.opticalshop.exception.ApiException;
import com.bhargava.opticalshop.exception.InternalServerException;
import com.bhargava.opticalshop.exception.UnauthorizedException;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private static final Logger log =
            LoggerFactory.getLogger(AuthController.class);

    private final IAuthService authService;
    private final SecurityContextRepository securityContextRepository;

    public AuthController(
            IAuthService authService,
            SecurityContextRepository securityContextRepository) {
        this.authService = authService;
        this.securityContextRepository = securityContextRepository;
    }

    @GetMapping("/csrf")
    public CsrfToken getCsrfToken(CsrfToken csrfToken) {
        try {
            return csrfToken;
        } catch (ApiException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Failed to retrieve CSRF token", exception);
            throw new InternalServerException(
                    "Unable to retrieve CSRF token",
                    exception
            );
        }
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request,
            HttpServletRequest httpRequest,
            HttpServletResponse httpResponse) {

        try {
            log.info("Login endpoint reached");

            LoginResponse user = authService.login(request);

            log.info("Authentication service returned successfully");

            httpRequest.getSession(true);
            httpRequest.changeSessionId();

            Authentication authentication =
                    new UsernamePasswordAuthenticationToken(
                            user.username(),
                            null,
                            List.of(new SimpleGrantedAuthority(user.role()))
                    );

            SecurityContext context =
                    SecurityContextHolder.createEmptyContext();

            context.setAuthentication(authentication);
            SecurityContextHolder.setContext(context);

            securityContextRepository.saveContext(
                    context,
                    httpRequest,
                    httpResponse
            );

            log.info("Login completed successfully");
            return ResponseEntity.ok(user);
        } catch (ApiException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Login endpoint failed", exception);
            throw new InternalServerException("Unable to log in", exception);
        }
    }

    @GetMapping("/me")
    public ResponseEntity<LoginResponse> getCurrentUser(
            Authentication authentication) {

        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                throw new UnauthorizedException("Authentication is required");
            }

            LoginResponse currentUser =
                    authService.getCurrentUser(authentication.getName());
            return ResponseEntity.ok(currentUser);
        } catch (ApiException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Current-user endpoint failed", exception);
            throw new InternalServerException(
                    "Unable to retrieve the current user",
                    exception
            );
        }
    }

    @PostMapping("/change-password")
    public ResponseEntity<Void> changePassword(
            @Valid @RequestBody ChangePasswordRequest request,
            Authentication authentication) {
        try {
            if (authentication == null || !authentication.isAuthenticated()) {
                throw new UnauthorizedException("Authentication is required");
            }

            authService.changePassword(authentication.getName(), request);
            return ResponseEntity.noContent().build();
        } catch (ApiException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Password change endpoint failed", exception);
            throw new InternalServerException(
                    "Unable to change password",
                    exception
            );
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpServletRequest request) {

        try {
            SecurityContextHolder.clearContext();

            var session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }

            log.info("User logged out");
            return ResponseEntity.noContent().build();
        } catch (ApiException exception) {
            throw exception;
        } catch (Exception exception) {
            log.error("Logout endpoint failed", exception);
            throw new InternalServerException("Unable to log out", exception);
        }
    }
}

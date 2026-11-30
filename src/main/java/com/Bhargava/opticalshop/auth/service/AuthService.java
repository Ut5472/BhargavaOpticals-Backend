
package com.bhargava.opticalshop.auth.service;

import com.bhargava.opticalshop.auth.dto.LoginRequest;
import com.bhargava.opticalshop.auth.dto.LoginResponse;
import com.bhargava.opticalshop.auth.dto.ChangePasswordRequest;
import com.bhargava.opticalshop.auth.entity.AppUser;
import com.bhargava.opticalshop.auth.repository.AppUserRepository;
import com.bhargava.opticalshop.exception.BadRequestException;
import com.bhargava.opticalshop.exception.InternalServerException;
import com.bhargava.opticalshop.exception.PersistenceException;
import com.bhargava.opticalshop.exception.UnauthorizedException;
import com.bhargava.opticalshop.exception.ApiException;
import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AuthService implements IAuthService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder) {

        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        try {
            if (request == null
                    || request.username() == null
                    || request.password() == null
                    || request.username().isBlank()
                    || request.password().isEmpty()) {
                throw new BadRequestException(
                        "Username and password are required"
                );
            }

            AppUser user = appUserRepository
                    .findByUsernameIgnoreCase(request.username().trim())
                    .orElseThrow(() -> new UnauthorizedException(
                            "Invalid username or password"
                    ));

            if (!Boolean.TRUE.equals(user.getActive())
                    || !passwordEncoder.matches(
                    request.password(),
                    user.getPasswordHash())) {
                throw new UnauthorizedException(
                        "Invalid username or password"
                );
            }

            return mapToResponse(user);
        } catch (ApiException exception) {
            throw exception;
        } catch (DataAccessException exception) {
            throw new PersistenceException(
                    "Unable to access user data",
                    exception
            );
        } catch (Exception exception) {
            throw new InternalServerException(
                    "Unable to authenticate user",
                    exception
            );
        }
    }

    @Override
    public LoginResponse getCurrentUser(String username) {
        try {
            AppUser user = appUserRepository
                    .findByUsernameIgnoreCase(username)
                    .filter(u -> Boolean.TRUE.equals(u.getActive()))
                    .orElseThrow(() -> new UnauthorizedException(
                            "User is inactive or does not exist"
                    ));

            return mapToResponse(user);
        } catch (ApiException exception) {
            throw exception;
        } catch (DataAccessException exception) {
            throw new PersistenceException(
                    "Unable to access user data",
                    exception
            );
        } catch (Exception exception) {
            throw new InternalServerException(
                    "Unable to retrieve user",
                    exception
            );
        }
    }

    @Override
    @Transactional
    public void changePassword(String username, ChangePasswordRequest request) {
        try {
            if (request == null
                    || request.currentPassword() == null
                    || request.newPassword() == null) {
                throw new BadRequestException(
                        "Current and new passwords are required"
                );
            }

            AppUser user = appUserRepository
                    .findByUsernameIgnoreCase(username)
                    .filter(u -> Boolean.TRUE.equals(u.getActive()))
                    .orElseThrow(() -> new UnauthorizedException(
                            "User is inactive or does not exist"
                    ));

            if (!passwordEncoder.matches(
                    request.currentPassword(),
                    user.getPasswordHash())) {
                throw new BadRequestException("Current password is incorrect");
            }
            if (passwordEncoder.matches(
                    request.newPassword(),
                    user.getPasswordHash())) {
                throw new BadRequestException(
                        "New password must be different from the current password"
                );
            }

            user.setPasswordHash(passwordEncoder.encode(request.newPassword()));
            appUserRepository.save(user);
        } catch (ApiException exception) {
            throw exception;
        } catch (DataAccessException exception) {
            throw new PersistenceException(
                    "Unable to update password",
                    exception
            );
        } catch (Exception exception) {
            throw new InternalServerException(
                    "Unable to update password",
                    exception
            );
        }
    }

    private LoginResponse mapToResponse(AppUser user) {

        return new LoginResponse(
                user.getUserId(),
                user.getUsername(),
                user.getFullName(),
                user.getRole()
        );
    }
}

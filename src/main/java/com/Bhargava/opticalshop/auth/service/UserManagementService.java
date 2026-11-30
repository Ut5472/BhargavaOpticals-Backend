package com.bhargava.opticalshop.auth.service;

import com.bhargava.opticalshop.auth.dto.CreateUserRequest;
import com.bhargava.opticalshop.auth.dto.UpdateUserRequest;
import com.bhargava.opticalshop.auth.dto.UserResponse;
import com.bhargava.opticalshop.auth.entity.AppUser;
import com.bhargava.opticalshop.auth.repository.AppUserRepository;
import com.bhargava.opticalshop.exception.ApiException;
import com.bhargava.opticalshop.exception.BadRequestException;
import com.bhargava.opticalshop.exception.ConflictException;
import com.bhargava.opticalshop.exception.InternalServerException;
import com.bhargava.opticalshop.exception.NotFoundException;
import com.bhargava.opticalshop.exception.PersistenceException;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class UserManagementService {

    private static final String ROLE_ADMIN = "ROLE_ADMIN";
    private static final Set<String> ALLOWED_ROLES = Set.of(
            ROLE_ADMIN,
            "ROLE_STAFF",
            "ROLE_VISITOR"
    );

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public UserManagementService(
            AppUserRepository appUserRepository,
            PasswordEncoder passwordEncoder
    ) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserResponse> getUsers() {
        try {
            return appUserRepository.findAll(Sort.by("userId"))
                    .stream()
                    .map(this::toResponse)
                    .toList();
        } catch (DataAccessException exception) {
            throw new PersistenceException(
                    "Unable to retrieve users",
                    exception
            );
        } catch (Exception exception) {
            throw new InternalServerException(
                    "Unable to retrieve users",
                    exception
            );
        }
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        try {
            if (request == null) {
                throw new BadRequestException("User details are required");
            }
            String role = request.role() == null ? null : request.role().trim();
            validateRole(role);

            String username = request.username().trim();
            String contactNumber = normalizeContactNumber(request.contactNumber());
            ensureUniqueUsername(username, null);
            ensureUniqueContactNumber(contactNumber, null);

            AppUser user = new AppUser();
            user.setUsername(username);
            user.setPasswordHash(passwordEncoder.encode(request.password()));
            user.setFullName(request.fullName().trim());
            user.setRole(role);
            user.setContactNumber(contactNumber);
            user.setActive(true);

            return toResponse(appUserRepository.saveAndFlush(user));
        } catch (ApiException exception) {
            throw exception;
        } catch (DataIntegrityViolationException exception) {
            throw new ConflictException(
                    "Username or contact number is already in use"
            );
        } catch (DataAccessException exception) {
            throw new PersistenceException(
                    "Unable to create user",
                    exception
            );
        } catch (Exception exception) {
            throw new InternalServerException(
                    "Unable to create user",
                    exception
            );
        }
    }

    @Transactional
    public UserResponse updateUser(Long userId, UpdateUserRequest request) {
        try {
            if (request == null) {
                throw new BadRequestException("User details are required");
            }
            String role = request.role() == null ? null : request.role().trim();
            validateRole(role);

            AppUser user = appUserRepository.findById(userId)
                    .orElseThrow(() -> new NotFoundException("User not found"));

            String username = request.username().trim();
            String contactNumber = normalizeContactNumber(request.contactNumber());
            ensureUniqueUsername(username, userId);
            ensureUniqueContactNumber(contactNumber, userId);
            ensureAnActiveAdminRemains(user, role, request.active());

            user.setUsername(username);
            user.setFullName(request.fullName().trim());
            user.setRole(role);
            user.setActive(request.active());
            user.setContactNumber(contactNumber);

            return toResponse(appUserRepository.saveAndFlush(user));
        } catch (ApiException exception) {
            throw exception;
        } catch (DataIntegrityViolationException exception) {
            throw new ConflictException(
                    "Username or contact number is already in use"
            );
        } catch (DataAccessException exception) {
            throw new PersistenceException(
                    "Unable to update user",
                    exception
            );
        } catch (Exception exception) {
            throw new InternalServerException(
                    "Unable to update user",
                    exception
            );
        }
    }

    private void validateRole(String role) {
        if (role == null || !ALLOWED_ROLES.contains(role.trim())) {
            throw new BadRequestException("User role is not supported");
        }
    }

    private void ensureUniqueUsername(String username, Long excludedUserId) {
        boolean exists = excludedUserId == null
                ? appUserRepository.existsByUsernameIgnoreCase(username)
                : appUserRepository.existsByUsernameIgnoreCaseAndUserIdNot(
                        username,
                        excludedUserId
                );
        if (exists) {
            throw new ConflictException("Username is already in use");
        }
    }

    private void ensureUniqueContactNumber(
            String contactNumber,
            Long excludedUserId
    ) {
        if (contactNumber == null) {
            return;
        }

        boolean exists = excludedUserId == null
                ? appUserRepository.existsByContactNumber(contactNumber)
                : appUserRepository.existsByContactNumberAndUserIdNot(
                        contactNumber,
                        excludedUserId
                );
        if (exists) {
            throw new ConflictException("Contact number is already in use");
        }
    }

    private void ensureAnActiveAdminRemains(
            AppUser user,
            String nextRole,
            Boolean nextActive
    ) {
        boolean currentlyActiveAdmin =
                ROLE_ADMIN.equals(user.getRole())
                        && Boolean.TRUE.equals(user.getActive());
        boolean remainsActiveAdmin =
                ROLE_ADMIN.equals(nextRole)
                        && Boolean.TRUE.equals(nextActive);

        if (currentlyActiveAdmin
                && !remainsActiveAdmin
                && appUserRepository.countByRoleAndActiveTrue(ROLE_ADMIN) <= 1) {
            throw new BadRequestException(
                    "At least one active administrator must remain"
            );
        }
    }

    private String normalizeContactNumber(String contactNumber) {
        if (contactNumber == null || contactNumber.isBlank()) {
            return null;
        }
        return contactNumber.trim();
    }

    private UserResponse toResponse(AppUser user) {
        return new UserResponse(
                user.getUserId(),
                user.getUsername(),
                user.getFullName(),
                user.getRole(),
                Boolean.TRUE.equals(user.getActive()),
                user.getCreatedAt(),
                user.getContactNumber()
        );
    }
}

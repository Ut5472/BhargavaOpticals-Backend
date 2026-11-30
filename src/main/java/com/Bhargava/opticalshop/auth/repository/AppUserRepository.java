package com.bhargava.opticalshop.auth.repository;

import com.bhargava.opticalshop.auth.entity.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;
import org.springframework.data.domain.Sort;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

    Optional<AppUser> findByUsernameIgnoreCase(String username);

    boolean existsByUsernameIgnoreCase(String username);

    boolean existsByUsernameIgnoreCaseAndUserIdNot(String username, Long userId);

    boolean existsByContactNumber(String contactNumber);

    boolean existsByContactNumberAndUserIdNot(String contactNumber, Long userId);

    long countByRoleAndActiveTrue(String role);

    @Override
    List<AppUser> findAll(Sort sort);
}
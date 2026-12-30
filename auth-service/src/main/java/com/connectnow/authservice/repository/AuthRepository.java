package com.connectnow.authservice.repository;

import com.connectnow.authservice.entity.AuthUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthRepository extends JpaRepository<AuthUser,Long>{
    Optional<AuthUser> findByEmail(String email);
    boolean existsByEmail(String email);
}

package com.SmartParking.smartparking.repository;

import com.SmartParking.smartparking.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository
        extends JpaRepository<User, Long> {

    // Spring generates:
    // SELECT * FROM users WHERE email=?
    Optional<User> findByEmail(String email);

    // Spring generates:
    // SELECT COUNT(*)>0 FROM users WHERE email=?
    Boolean existsByEmail(String email);
}

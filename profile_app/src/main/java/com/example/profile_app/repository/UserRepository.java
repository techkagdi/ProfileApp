package com.example.profile_app.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.profile_app.modal.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

}
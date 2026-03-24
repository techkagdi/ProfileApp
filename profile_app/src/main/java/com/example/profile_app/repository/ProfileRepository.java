package com.example.profile_app.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.profile_app.modal.Profile;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, Long> {

    Optional<Profile> findBySlug(String slug);

    boolean existsBySlug(String slug);

}
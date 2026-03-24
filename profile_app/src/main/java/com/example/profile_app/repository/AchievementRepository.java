package com.example.profile_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.profile_app.modal.Achievement;

import java.util.List;

public interface AchievementRepository extends JpaRepository<Achievement, Long> {

    List<Achievement> findByProfileId(Long profileId);

}
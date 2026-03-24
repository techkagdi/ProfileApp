package com.example.profile_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.profile_app.modal.WorkExperience;

import java.util.List;

public interface WorkExperienceRepository extends JpaRepository<WorkExperience, Long> {

    List<WorkExperience> findByProfileId(Long profileId);

}
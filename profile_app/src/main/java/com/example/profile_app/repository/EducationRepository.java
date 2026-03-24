package com.example.profile_app.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.profile_app.modal.Education;

import java.util.List;

public interface EducationRepository extends JpaRepository<Education, Long> {

    List<Education> findByProfileId(Long profileId);

}
package com.example.profile_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.profile_app.modal.TechnicalSkill;

import java.util.List;

public interface TechnicalSkillRepository extends JpaRepository<TechnicalSkill, Long> {

    List<TechnicalSkill> findByProfileId(Long profileId);

}
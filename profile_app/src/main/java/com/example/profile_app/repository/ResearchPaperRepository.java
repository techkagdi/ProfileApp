package com.example.profile_app.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.profile_app.modal.ResearchPaper;

import java.util.List;

public interface ResearchPaperRepository extends JpaRepository<ResearchPaper, Long> {

    List<ResearchPaper> findByProfileId(Long profileId);

}
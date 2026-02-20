package com.portal.FSAD_internship_portal.repository;


import com.portal.FSAD_internship_portal.model.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
	List<Feedback> findByStudentId(Long studentId);

	List<Feedback> findByInternshipId(Long internshipId);
}

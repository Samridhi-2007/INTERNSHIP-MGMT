package com.portal.FSAD_internship_portal.repository;


import com.portal.FSAD_internship_portal.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
	List<Task> findByStudentId(Long studentId);

	List<Task> findByInternshipId(Long internshipId);
}

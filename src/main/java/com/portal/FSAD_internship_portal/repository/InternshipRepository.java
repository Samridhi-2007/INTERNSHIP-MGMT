package com.portal.FSAD_internship_portal.repository;


import com.portal.FSAD_internship_portal.model.Internship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InternshipRepository extends JpaRepository<Internship, Long> {
	// no extra code needed
}

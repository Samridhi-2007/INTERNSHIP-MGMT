package com.portal.FSAD_internship_portal.repository;


import com.portal.FSAD_internship_portal.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
	User findByEmail(String email);
}

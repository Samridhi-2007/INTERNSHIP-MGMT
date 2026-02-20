package com.portal.FSAD_internship_portal.service;


import com.portal.FSAD_internship_portal.model.Feedback;
import com.portal.FSAD_internship_portal.repository.FeedbackRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FeedbackService {

	private final FeedbackRepository feedbackRepository;

	public FeedbackService(FeedbackRepository feedbackRepository) {
		this.feedbackRepository = feedbackRepository;
	}

	public List<Feedback> getAllFeedbacks() {
		return feedbackRepository.findAll();
	}

	public List<Feedback> getFeedbacksByStudentId(Long studentId) {
		return feedbackRepository.findByStudentId(studentId);
	}

	public List<Feedback> getFeedbacksByInternshipId(Long internshipId) {
		return feedbackRepository.findByInternshipId(internshipId);
	}

	public Feedback saveFeedback(Feedback feedback) {
		return feedbackRepository.save(feedback);
	}

	public void deleteFeedback(Long id) {
		feedbackRepository.deleteById(id);
	}
}

package com.ecommerce.project.service;

import java.util.List;

import com.ecommerce.project.entities.Feedback;

public interface FeedbackService {

	void saveFeedback(Feedback feedback);

	List<Feedback> findAllFeedbacks();

}

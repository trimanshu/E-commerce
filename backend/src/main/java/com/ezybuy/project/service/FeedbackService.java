package com.ezybuy.project.service;

import java.util.List;

import com.ezybuy.project.entities.Feedback;

public interface FeedbackService {

	void saveFeedback(Feedback feedback);

	List<Feedback> findAllFeedbacks();

}

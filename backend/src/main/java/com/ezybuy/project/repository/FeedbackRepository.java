package com.ezybuy.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ezybuy.project.entities.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer>{

}

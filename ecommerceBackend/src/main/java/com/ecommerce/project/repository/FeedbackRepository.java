package com.ecommerce.project.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.project.entities.Feedback;

public interface FeedbackRepository extends JpaRepository<Feedback, Integer>{

}

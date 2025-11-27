package com.educonsultancy.FeedbackService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;




@Service
public class FeedbackService {
	
	@Autowired 
	FeedbackRepository repo ;
	
	public Feedback saveFeedback(Feedback feedback) {
		return repo.save(feedback);
	}

}

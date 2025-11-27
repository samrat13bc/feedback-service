package com.educonsultancy.FeedbackService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/feedback")
@Slf4j
public class FeedbackController {
	
	@Autowired
	private FeedbackService service2;
	
	@PostMapping("/")
	public Feedback saveFeedbackMessage(@RequestBody Feedback feedback) {
		
		return service2.saveFeedback(feedback);
		
	}

}

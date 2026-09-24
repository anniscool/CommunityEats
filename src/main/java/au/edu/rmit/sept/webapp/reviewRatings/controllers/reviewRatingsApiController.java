package au.edu.rmit.sept.webapp.reviewRatings.controllers;

import au.edu.rmit.sept.webapp.reviewRatings.repositories.reviewRatingsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reviewApi") //needs to have different name than the mealListing api
public class reviewRatingsApiController {

    @Autowired
    reviewRatingsRepository reviewRatingsRepository;


}

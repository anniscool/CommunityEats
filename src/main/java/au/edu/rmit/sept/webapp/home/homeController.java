package au.edu.rmit.sept.webapp.home;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class homeController {
    @GetMapping("/")

    //extension task 2: personalised recommendations
    public String home(Model model){
        //if buyer, then authenticate as buyer.
        //get that buyer's orders. if no orders -> get all listings and display
        //if YES orders, then get the cuisine type of those orders and show on carousel
        //alternative to carousel is to make a separate view

        //grab from database separately using another repo method -> all pages link to search.html

        //carousel refs:
        //https://stackoverflow.com/questions/20007610/bootstrap-carousel-multiple-frames-at-once

        return "index.html";
    }

}


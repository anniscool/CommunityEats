package au.edu.rmit.sept.webapp.admin.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class adminController {
    @GetMapping("/adminDashboard")
    public String home(Model model){
        return "admin/adminDashboard.html";
    }
}

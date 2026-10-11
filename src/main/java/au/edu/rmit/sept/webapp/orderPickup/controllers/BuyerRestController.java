package au.edu.rmit.sept.webapp.orderPickup.controllers;

import au.edu.rmit.sept.webapp.orderPickup.models.OrderItem;
import au.edu.rmit.sept.webapp.orderPickup.repositories.BuyerDashRepository;
import au.edu.rmit.sept.webapp.orderPickup.services.BuyerDashService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orderApi")
public class BuyerRestController {
    @Autowired
    BuyerDashService service;

    @GetMapping("/orderItem/{id}")
    public OrderItem getOrderItemById(@PathVariable("id") int id){
        return service.getOrderItemById(id);
    }

}

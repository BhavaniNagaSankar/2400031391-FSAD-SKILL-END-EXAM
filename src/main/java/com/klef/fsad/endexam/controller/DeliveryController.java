package com.klef.fsad.endexam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.klef.fsad.endexam.model.Delivery;
import com.klef.fsad.endexam.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController 
{
    @Autowired
    private DeliveryService deliveryService;

    @PostMapping("/add")
    public Delivery addDelivery(@RequestBody Delivery delivery) 
    {
        return deliveryService.addDelivery(delivery);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDelivery(@PathVariable int id) 
    {
        deliveryService.deleteDelivery(id);
        return "Delivery Deleted Successfully";
    }
}
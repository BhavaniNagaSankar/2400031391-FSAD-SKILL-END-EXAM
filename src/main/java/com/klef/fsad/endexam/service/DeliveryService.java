package com.klef.fsad.endexam.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.klef.fsad.endexam.model.Delivery;
import com.klef.fsad.endexam.repository.DeliveryRepository;

@Service
public class DeliveryService 
{
    @Autowired
    private DeliveryRepository deliveryRepository;

    public Delivery addDelivery(Delivery delivery) 
    {
        return deliveryRepository.save(delivery);
    }

    public void deleteDelivery(int deliveryId) 
    {
        deliveryRepository.deleteById(deliveryId);
    }
}
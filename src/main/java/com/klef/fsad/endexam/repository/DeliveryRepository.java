package com.klef.fsad.endexam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.klef.fsad.endexam.model.Delivery;

public interface DeliveryRepository extends JpaRepository<Delivery, Integer> 
{
}
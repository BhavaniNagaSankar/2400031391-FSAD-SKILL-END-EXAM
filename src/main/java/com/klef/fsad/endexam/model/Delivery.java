package com.klef.fsad.endexam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Delivery 
{
    @Id
    private int deliveryId;

    private String name;
    private LocalDate date;
    private String status;

    public int getDeliveryId() 
    {
        return deliveryId;
    }

    public void setDeliveryId(int deliveryId) 
    {
        this.deliveryId = deliveryId;
    }

    public String getName() 
    {
        return name;
    }

    public void setName(String name) 
    {
        this.name = name;
    }

    public LocalDate getDate() 
    {
        return date;
    }

    public void setDate(LocalDate date) 
    {
        this.date = date;
    }

    public String getStatus() 
    {
        return status;
    }

    public void setStatus(String status) 
    {
        this.status = status;
    }
}
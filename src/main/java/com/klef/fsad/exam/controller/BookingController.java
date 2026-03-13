package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Booking;
import com.klef.fsad.exam.service.BookingService;

@RestController
public class BookingController 
{

    @Autowired
    BookingService service;

    @PostMapping("/addbooking")
    public Booking addBooking(@RequestBody Booking b)
    {
        return service.addBooking(b);
    }

    @DeleteMapping("/deletebooking/{id}")
    public String deleteBooking(@PathVariable int id)
    {
        service.deleteBooking(id);
        return "Booking Deleted Successfully";
    }
}
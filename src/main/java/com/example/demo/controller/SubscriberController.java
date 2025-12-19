package com.example.demo.controller;

import com.example.demo.entity.Subscriber;
import com.example.demo.repository.SubscriberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscribe")
@CrossOrigin
public class SubscriberController {

    @Autowired
    private SubscriberRepository subscriberRepository;

    // Landing Page: Subscribe
    @PostMapping
    public Subscriber subscribe(@RequestBody Subscriber subscriber) {
        return subscriberRepository.save(subscriber);
    }

    // Admin Panel: View Subscribers
    @GetMapping
    public List<Subscriber> getAllSubscribers() {
        return subscriberRepository.findAll();
    }
}

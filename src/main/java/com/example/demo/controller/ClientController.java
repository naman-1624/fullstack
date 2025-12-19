package com.example.demo.controller;

import com.example.demo.entity.Client;
import com.example.demo.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clients")
@CrossOrigin
public class ClientController {

    @Autowired
    private ClientRepository clientRepository;

    // Admin: Add Client
    @PostMapping
    public Client addClient(@RequestBody Client client) {
        return clientRepository.save(client);
    }

    // Landing Page: View Clients
    @GetMapping
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }
}

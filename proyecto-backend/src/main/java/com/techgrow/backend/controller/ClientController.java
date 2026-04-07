package com.techgrow.backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.techgrow.backend.dto.ClientDTO;
import com.techgrow.backend.service.ClientService;


@RestController
public class ClientController {
    
    @Autowired
    private ClientService clientService;

    @GetMapping("/client/{id}")
    public ClientDTO getClientById(@PathVariable("id") Long id) {
        System.out.println("ID recibido: " + id);
        return clientService.findClientById(id);
    }
    

}

package com.techgrow.backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.techgrow.backend.dto.ClientDTO;
import com.techgrow.backend.entity.Client;
import com.techgrow.backend.repository.ClientRepository;

@Service
public class ClientServiceImpl implements ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Override
    public ClientDTO findClientById(Long id) {
        
        Client client = clientRepository.findById(id).orElse(new Client());

        ClientDTO clientDTO = new ClientDTO();
        clientDTO.setId(client.getId());
        clientDTO.setName(client.getName());

        return clientDTO;
    }

}

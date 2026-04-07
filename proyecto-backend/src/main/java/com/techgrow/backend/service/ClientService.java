package com.techgrow.backend.service;

import com.techgrow.backend.dto.ClientDTO;

public interface ClientService {

    public ClientDTO findClientById(Long id);

}

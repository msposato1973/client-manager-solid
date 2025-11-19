package com.demo.clientmanager.service;

import com.demo.clientmanager.dto.ClientDTO;
import java.util.List;
public interface ClientService {
    ClientDTO create(ClientDTO cake);
    ClientDTO update(Long id, ClientDTO cake);
    void delete(Long id);
    ClientDTO getById(Long id);
    List<ClientDTO> getAll();
}

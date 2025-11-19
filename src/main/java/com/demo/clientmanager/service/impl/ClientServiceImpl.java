package com.demo.clientmanager.service.impl;


import com.demo.clientmanager.dto.ClientDTO;
import com.demo.clientmanager.entity.ClientEntity;
import com.demo.clientmanager.mapper.ClientMapper;
import com.demo.clientmanager.repository.ClientRepository;
import com.demo.clientmanager.exception.ClientNotFoundException;
import com.demo.clientmanager.service.ClientService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;

    public ClientServiceImpl(ClientRepository repository) {
        this.repository = repository;
    }

    @Override
    public ClientDTO create(ClientDTO dto) {
        ClientEntity saved = repository.save(ClientMapper.toEntity(dto));
        return ClientMapper.toDTO(saved);
    }

    @Override
    public ClientDTO update(Long id, ClientDTO dto) {
        ClientEntity existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Client not found"));
        existing.setDescription(dto.getDescription());
        existing.setRating(dto.getRating());
        existing.setName(dto.getName());

        ClientEntity updated = repository.save(existing);

        return  ClientMapper.toDTO(updated);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ClientNotFoundException("Cake not found: " + id);
        repository.deleteById(id);
    }

    @Override
    public ClientDTO getById(Long id) {
        return repository.findById(id).map(ClientMapper::toDTO)
                .orElseThrow(() -> new ClientNotFoundException("Cake not found: " + id));
    }

    @Override
    public List<ClientDTO> getAll() {
        return repository.findAll().stream().map(ClientMapper::toDTO).collect(Collectors.toList());
    }
}

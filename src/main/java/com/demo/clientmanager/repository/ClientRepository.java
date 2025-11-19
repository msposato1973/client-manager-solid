package com.demo.clientmanager.repository;

import com.demo.clientmanager.entity.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<ClientEntity, Long> {}

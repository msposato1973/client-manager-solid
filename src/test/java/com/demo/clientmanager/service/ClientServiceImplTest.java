package com.demo.clientmanager.service;

import com.demo.clientmanager.repository.ClientRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class ClientServiceImplTest {

    @Test
    void create_savesClient() {
        ClientRepository clientRepository = Mockito.mock(ClientRepository.class);
    }
}

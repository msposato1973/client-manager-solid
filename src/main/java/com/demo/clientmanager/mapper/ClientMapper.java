package com.demo.clientmanager.mapper;

import com.demo.clientmanager.dto.ClientDTO;
import com.demo.clientmanager.entity.ClientEntity;

public class ClientMapper {

    public static ClientDTO toDTO(ClientEntity c) {
        if (c == null) return null;
        return ClientDTO.builder()
                .id(c.getId())
                .name(c.getName())
                .description(c.getDescription())
                .rating(c.getRating())
                .build();
    }

    public static ClientEntity toEntity(ClientDTO c) {
        if (c == null) return null;
        return ClientEntity.builder()
                .id(c.getId())
                .name(c.getName())
                .description(c.getDescription())
                .rating(c.getRating())
                .build();
    }
}

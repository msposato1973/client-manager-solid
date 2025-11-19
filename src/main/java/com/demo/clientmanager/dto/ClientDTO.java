package com.demo.clientmanager.dto;


import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClientDTO {
    private Long id;


    @NotBlank(message = "name is required")
    private String name;


    private String description;


    @DecimalMin(value = "0.0")
    @DecimalMax(value = "5.0")
    private Double rating;
}

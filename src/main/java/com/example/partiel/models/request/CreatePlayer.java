package com.example.partiel.models.request;

import com.example.partiel.models.utils.PlayerPosition;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import lombok.Data;

@Data
public class CreatePlayer {

    @NotBlank
    @Size(max = 255)
    private String name;

    @NotBlank
    @Size(max = 1000)
    private String country;

    @NotNull
    private PlayerPosition position;

}
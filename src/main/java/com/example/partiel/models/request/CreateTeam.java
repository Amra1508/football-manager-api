package com.example.partiel.models.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateTeam {

    @NotBlank(message = "Le nom de l'équipe est obligatoire")
    @Size(max = 255, message = "Le nom ne doit pas dépasser 255 caractères")
    private String name;

    @NotBlank(message = "Le pays est obligatoire")
    @Size(max = 1000, message = "Le pays ne doit pas dépasser 1000 caractères")
    private String country;

    @NotBlank(message = "La description est obligatoire")
    @Size(max = 255, message = "La description ne doit pas dépasser 255 caractères")
    private String description;

}
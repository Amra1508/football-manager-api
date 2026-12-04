package com.example.partiel.models.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class TransferPlayer {

    @NotNull(message = "La nouvelle équipe est obligatoire")
    @Positive(message = "L'identifiant doit être positif")
    private Long teamId;

}
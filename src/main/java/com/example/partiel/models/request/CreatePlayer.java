package com.example.partiel.models.request;

import com.example.partiel.models.utils.PlayerPosition;

import lombok.Data;

@Data
public class CreatePlayer {

    private String name;

    private String country;

    private PlayerPosition position;

}

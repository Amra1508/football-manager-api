package com.example.partiel.models.response;

import com.example.partiel.models.utils.PlayerPosition;

import lombok.Data;

@Data 
public class PlayerMsg {

    private Long id;

    private String name;

    private String country;

    private PlayerPosition position;

    private String creationDate;

    private String lastModified;

}

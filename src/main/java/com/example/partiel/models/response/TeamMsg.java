package com.example.partiel.models.response;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data
public class TeamMsg {

    private Long id;

    private String name;

    private String country;

    private String description;

    private String creationDate;

    private String lastModified;

    private List<PlayerMsg> players = new ArrayList<>();
}

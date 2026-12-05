package com.example.partiel.models.response;

import lombok.Data;

@Data
public class TeamMsg {

    private Long id;

    private String name;

    private String country;

    private String description;

    private String creationDate;

    private String lastModified;

}
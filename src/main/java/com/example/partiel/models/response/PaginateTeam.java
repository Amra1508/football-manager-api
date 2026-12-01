package com.example.partiel.models.response;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;

@Data 
public class PaginateTeam {

    List<TeamMsg> teams = new ArrayList<>();

    Integer totalCount;
    
}

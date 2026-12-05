package com.example.partiel.models.response;

import java.util.ArrayList;
import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
public class TeamDetailsMsg extends TeamMsg {

    private List<PlayerMsg> players = new ArrayList<>();

}
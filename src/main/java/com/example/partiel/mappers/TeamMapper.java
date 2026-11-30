package com.example.partiel.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import com.example.partiel.db.Team;
import com.example.partiel.models.response.TeamMsg;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TeamMapper {

    TeamMsg toMsg(Team team);

    List<TeamMsg> toListMsg(List<Team> teams);

}
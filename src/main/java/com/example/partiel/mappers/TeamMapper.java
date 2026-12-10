package com.example.partiel.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

import com.example.partiel.db.Team;
import com.example.partiel.models.request.CreateTeam;
import com.example.partiel.models.response.PaginateTeam;
import com.example.partiel.models.response.TeamDetailsMsg;
import com.example.partiel.models.response.TeamMsg;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface TeamMapper {

    TeamMsg toTeamMsg(Team team);

    TeamDetailsMsg toDetailsMsg(Team team);

    PaginateTeam toPaginatedMsg(List<Team> teams, long totalCount);

    @Mapping(target = "stadium", ignore = true)
    @Mapping(target = "competitions", ignore = true)

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "lastModified", ignore = true)
    @Mapping(target = "players", ignore = true)
    Team toEntity(CreateTeam request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "lastModified", ignore = true)
    @Mapping(target = "players", ignore = true)
    @Mapping(target = "competitions", ignore = true)
    @Mapping(target = "stadium", ignore = true)
    void updateEntity(CreateTeam request, @MappingTarget Team team);

}
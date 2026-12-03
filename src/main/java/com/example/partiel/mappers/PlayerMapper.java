package com.example.partiel.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.example.partiel.db.Player;
import com.example.partiel.models.request.CreatePlayer;
import com.example.partiel.models.response.PlayerMsg;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PlayerMapper {

    PlayerMsg toPlayerMsg(Player player);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "creationDate", ignore = true)
    @Mapping(target = "lastModified", ignore = true)
    @Mapping(target = "team", ignore = true)
    Player toEntity(CreatePlayer request);

}

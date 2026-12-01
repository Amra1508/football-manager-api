package com.example.partiel.controllers;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.partiel.db.Team;
import com.example.partiel.mappers.TeamMapper;
import com.example.partiel.models.response.PaginateTeam;
import com.example.partiel.services.TeamService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;
    private final TeamMapper teamMapper;

    @GetMapping("/teams")
    public ResponseEntity<PaginateTeam> getTeams(
        @RequestParam(name = "index", defaultValue = "0") int index,
        @RequestParam(name = "search", defaultValue = "") String search,
        @RequestParam(name = "limit", defaultValue = "25") int limit
    ) {

        Page<Team> teams = teamService.getTeams(index, search, limit);

        PaginateTeam result = teamMapper.toPaginatedMsg(teams.getContent(), teams.getSize());

        return ResponseEntity.ok(result);
    }

}
package com.example.partiel.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.partiel.db.Team;
import com.example.partiel.mappers.TeamMapper;
import com.example.partiel.models.response.TeamMsg;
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
    public ResponseEntity<List<TeamMsg>> getTeams() {

        List<Team> teams = teamService.getTeams();

        List<TeamMsg> result = teamMapper.toListMsg(teams);

        return ResponseEntity.ok(result);
    }

}
package com.example.partiel.controllers;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.partiel.db.Team;
import com.example.partiel.mappers.TeamMapper;
import com.example.partiel.models.request.CreateTeam;
import com.example.partiel.models.response.PaginateTeam;
import com.example.partiel.models.response.TeamDetailsMsg;
import com.example.partiel.models.response.TeamMsg;
import com.example.partiel.services.TeamService;

import jakarta.validation.Valid;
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

    @GetMapping(value = {"/teams/{id}"})
    public ResponseEntity<TeamDetailsMsg> getTeam(@PathVariable(required = true) Long id) {
        Optional<Team> team = teamService.getTeamById(id);
        if (team.isPresent()) {
            TeamDetailsMsg result = teamMapper.toDetailsMsg(team.get());
            return ResponseEntity.ok(result);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @PostMapping(value = {"/teams"})
    public ResponseEntity<TeamMsg> postTeam(@RequestBody @Valid CreateTeam request) { 
        TeamMsg result = teamService.createTeam(request);
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @DeleteMapping(value = {"/teams/{id}"})
    public ResponseEntity<Void> deleteTeam(@PathVariable(required = true) Long id) {
        teamService.deleteTeam(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @PutMapping(value = "/teams/{id}")
    public ResponseEntity<TeamMsg> updateTeam(@PathVariable Long id, @RequestBody @Valid CreateTeam request) {

        Optional<Team> team = teamService.updateTeam(id, request);

        if (team.isPresent()) {
            TeamMsg result = teamMapper.toTeamMsg(team.get());
            return ResponseEntity.ok(result);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

}
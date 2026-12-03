package com.example.partiel.services;

import org.springframework.data.domain.Pageable;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.partiel.db.Team;
import com.example.partiel.mappers.TeamMapper;
import com.example.partiel.models.request.CreateTeam;
import com.example.partiel.models.response.TeamMsg;
import com.example.partiel.repositories.TeamRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;
    private final TeamMapper teamMapper;


    @Transactional(readOnly = true)
    public Page<Team> getTeams(int index, String search, int limit) {

        log.info("Fetching all teams");

        Pageable pageable = PageRequest.of(index, limit);

        Page<Team> teamPage = teamRepository.listTeams(search, pageable);

        return teamPage;
    }

    @Transactional(readOnly = true)
    public Optional<Team> getTeamById(Long id) {

        log.info("Fetching team : {}", id);

        return teamRepository.findById(id);
    }

    @Transactional
    public TeamMsg createTeam(CreateTeam request) {
        log.info("Registering new Team with Name: '{}', country: '{}', description: '{}' ", request.getName(), request.getCountry(), request.getDescription());
        Team entity = teamMapper.toEntity(request);
        Team saved = teamRepository.save(entity);
        return teamMapper.toTeamMsg(saved);
    }

    public void deleteTeam(Long id) {
        log.info("Deleted team : {}", id);
        teamRepository.deleteById(id);
    }

    @Transactional
    public Optional<Team> updateTeam(Long id, CreateTeam request) {

        log.info("Updating team with id: {}", id);

        Optional<Team> team = teamRepository.findById(id);

        if (team.isPresent()) {
            teamMapper.updateEntity(request, team.get());
            return Optional.of(teamRepository.save(team.get()));
        }

        return Optional.empty();
    }

}
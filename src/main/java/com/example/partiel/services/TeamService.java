package com.example.partiel.services;

import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.partiel.db.Team;
import com.example.partiel.mappers.TeamMapper;
import com.example.partiel.models.request.CreateTeam;
import com.example.partiel.models.response.TeamMsg;
import com.example.partiel.repositories.TeamRepository;

import jakarta.persistence.EntityNotFoundException;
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
    public Team getTeamById(Long id) {

        log.info("Fetching team : {}", id);

        return teamRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Équipe introuvable"));
    }

    @Transactional
    public TeamMsg createTeam(CreateTeam request) {
        log.info("Registering new Team with Name: '{}', country: '{}', description: '{}' ", request.getName(), request.getCountry(), request.getDescription());
        Team entity = teamMapper.toEntity(request);
        Team saved = teamRepository.save(entity);
        return teamMapper.toTeamMsg(saved);
    }

    @Transactional
    public void deleteTeam(Long id) {

        Team team = teamRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Équipe introuvable"));

        teamRepository.delete(team);
    }

    @Transactional
    public Team updateTeam(Long id, CreateTeam request) {

        log.info("Updating team with id: {}", id);

        Team team = teamRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Équipe introuvable"));

        teamMapper.updateEntity(request, team);

        return teamRepository.save(team);
    }

}
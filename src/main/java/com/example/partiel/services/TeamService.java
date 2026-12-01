package com.example.partiel.services;

import org.springframework.data.domain.Pageable;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.partiel.db.Team;
import com.example.partiel.repositories.TeamRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;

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

}
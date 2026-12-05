package com.example.partiel.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.partiel.db.Player;
import com.example.partiel.db.Team;
import com.example.partiel.mappers.PlayerMapper;
import com.example.partiel.models.request.CreatePlayer;
import com.example.partiel.models.request.TransferPlayer;
import com.example.partiel.models.response.PlayerMsg;
import com.example.partiel.repositories.PlayerRepository;
import com.example.partiel.repositories.TeamRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;
    private final TeamRepository teamRepository;

    @Transactional
    public PlayerMsg postPlayer(Long id, CreatePlayer request){
        log.info("Registering new Player with Name: '{}', country: '{}', position: '{}' ", request.getName(), request.getCountry(), request.getPosition());
        Team team = teamRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Équipe introuvable"));
        Player entity = playerMapper.toEntity(request);
        team.addPlayer(entity);
        Player saved = playerRepository.save(entity);
        return playerMapper.toPlayerMsg(saved);
    }

    @Transactional
    public void deletePlayer(Long id, Long playerId) {

        Player player = playerRepository.findById(playerId).orElseThrow(() -> new EntityNotFoundException("Joueur introuvable"));

        if (!player.getTeam().getId().equals(id)) {

            throw new EntityNotFoundException(
                "Le joueur n'appartient pas à cette équipe"
            );
        }

        playerRepository.delete(player);
    }

    @Transactional
    public PlayerMsg updatePlayer(Long id, Long playerId, TransferPlayer request) {

        Player player = playerRepository.findById(playerId).orElseThrow(() -> new EntityNotFoundException("Joueur introuvable"));

        if (!player.getTeam().getId().equals(id)) {
            throw new EntityNotFoundException("Le joueur n'appartient pas à cette équipe");
        }

        Team team = teamRepository.findById(request.getTeamId()).orElseThrow(() -> new EntityNotFoundException("Équipe introuvable"));

        player.setTeam(team);

        Player saved = playerRepository.save(player);

        return playerMapper.toPlayerMsg(saved);
    }

}

package com.example.partiel.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.partiel.db.Player;
import com.example.partiel.models.request.CreatePlayer;
import com.example.partiel.models.request.TransferPlayer;
import com.example.partiel.models.response.PlayerMsg;
import com.example.partiel.services.PlayerService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@Slf4j
@RequiredArgsConstructor
public class PlayerController {

    
    private final PlayerService playerService;

    @PostMapping(value = {"/teams/{id}/players"})
    public ResponseEntity<PlayerMsg> postPlayer(@PathVariable(required = true) Long id, @RequestBody @Valid CreatePlayer request) { 
        PlayerMsg player = playerService.postPlayer(id, request);
        return ResponseEntity.ok(player);
    }

    @DeleteMapping(value = {"/teams/{id}/players/{playerId}"})
    public ResponseEntity<Void> deletePlayer(@PathVariable(required = true) Long id, Player player,
            @PathVariable(required = true) Long playerId) {
        playerService.deletePlayer(id, player, playerId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @PutMapping(value = {"/teams/{id}/players/{playerId}"})
    public ResponseEntity<PlayerMsg> updatePlayer(
            @PathVariable(required = true) Long id,
            @PathVariable(required = true) Long playerId,
            @RequestBody @Valid TransferPlayer request) {

        PlayerMsg player = playerService.updatePlayer(id, playerId, request);

        return ResponseEntity.ok(player);
    }

}

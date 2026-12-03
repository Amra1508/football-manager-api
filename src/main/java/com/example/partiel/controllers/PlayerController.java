package com.example.partiel.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.partiel.models.request.CreatePlayer;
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

}

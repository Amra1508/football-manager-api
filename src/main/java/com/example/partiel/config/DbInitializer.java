package com.example.partiel.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;

import com.example.partiel.db.Player;
import com.example.partiel.db.Team;
import com.example.partiel.models.utils.PlayerPosition;
import com.example.partiel.repositories.TeamRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Configuration
@RequiredArgsConstructor
@ConditionalOnProperty(
    name = "app.db-init.enabled",
    havingValue = "true",
    matchIfMissing = true
)
public class DbInitializer implements CommandLineRunner {

    private final TeamRepository teamRepository;

    public Player createPlayer(String name, String country, PlayerPosition position) {
        Player result = new Player();
        result.setName(name);
        result.setCountry(country);
        result.setPosition(position);
        return result;
    }

    public Team createTeam(String name, String country, String description) {
        Team result = new Team();
        result.setName(name);
        result.setCountry(country);
        result.setDescription(description);
        return result;
    }

    @Override
    public void run(String... args) {

        log.info("Starting database initialization");

        for (var i = 0; i < 10; i++) {

            Team team = createTeam(
                "Les bleus " + i,
                "France",
                "C'est la meilleure équipe " + i
            );

            Player player = createPlayer(
                "Bob " + i,
                "France",
                PlayerPosition.ATTACKER
            );

            team.addPlayer(player);

            teamRepository.save(team);
        }

        log.info("Database initialization completed");
    }
}
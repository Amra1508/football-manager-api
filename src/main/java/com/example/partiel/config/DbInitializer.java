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

    public Player createPlayer(
        String name,
        String country,
        PlayerPosition position
    ) {
        Player result = new Player();
        result.setName(name);
        result.setCountry(country);
        result.setPosition(position);
        return result;
    }

    public Team createTeam(
        String name,
        String country,
        String description
    ) {
        Team result = new Team();
        result.setName(name);
        result.setCountry(country);
        result.setDescription(description);
        return result;
    }

    public void saveTeam(Team team, Player... players) {
        for (Player player : players) {
            team.addPlayer(player);
        }

        teamRepository.save(team);
    }

    @Override
    public void run(String... args) {

        log.info("Starting database initialization");

        if (teamRepository.count() > 0) {
            log.info("Database already initialized");
            return;
        }

        saveTeam(
            createTeam(
                "Les Bleus",
                "France",
                "Champions du monde en 1998 et 2018."
            ),
            createPlayer("Mike Maignan", "France", PlayerPosition.GOALKEEPER),
            createPlayer("Jules Koundé", "France", PlayerPosition.DEFENDER),
            createPlayer("William Saliba", "France", PlayerPosition.DEFENDER),
            createPlayer("Aurélien Tchouaméni", "France", PlayerPosition.MIDFIELDER),
            createPlayer("Kylian Mbappé", "France", PlayerPosition.ATTACKER),
            createPlayer("Ousmane Dembélé", "France", PlayerPosition.ATTACKER)
        );

        saveTeam(
            createTeam(
                "Albiceleste",
                "Argentine",
                "Sélection championne du monde en 2022."
            ),
            createPlayer("Emiliano Martínez", "Argentine", PlayerPosition.GOALKEEPER),
            createPlayer("Cristian Romero", "Argentine", PlayerPosition.DEFENDER),
            createPlayer("Nicolás Otamendi", "Argentine", PlayerPosition.DEFENDER),
            createPlayer("Enzo Fernández", "Argentine", PlayerPosition.MIDFIELDER),
            createPlayer("Lionel Messi", "Argentine", PlayerPosition.ATTACKER),
            createPlayer("Julián Álvarez", "Argentine", PlayerPosition.ATTACKER)
        );

        saveTeam(
            createTeam(
                "Seleção das Quinas",
                "Portugal",
                "Vainqueur du championnat d'Europe en 2016."
            ),
            createPlayer("Diogo Costa", "Portugal", PlayerPosition.GOALKEEPER),
            createPlayer("Rúben Dias", "Portugal", PlayerPosition.DEFENDER),
            createPlayer("João Cancelo", "Portugal", PlayerPosition.DEFENDER),
            createPlayer("Bruno Fernandes", "Portugal", PlayerPosition.MIDFIELDER),
            createPlayer("Cristiano Ronaldo", "Portugal", PlayerPosition.ATTACKER),
            createPlayer("Rafael Leão", "Portugal", PlayerPosition.ATTACKER)
        );

        saveTeam(
            createTeam(
                "Seleção",
                "Brésil",
                "Sélection historique aux cinq Coupes du monde."
            ),
            createPlayer("Alisson Becker", "Brésil", PlayerPosition.GOALKEEPER),
            createPlayer("Marquinhos", "Brésil", PlayerPosition.DEFENDER),
            createPlayer("Éder Militão", "Brésil", PlayerPosition.DEFENDER),
            createPlayer("Bruno Guimarães", "Brésil", PlayerPosition.MIDFIELDER),
            createPlayer("Vinícius Júnior", "Brésil", PlayerPosition.ATTACKER),
            createPlayer("Rodrygo", "Brésil", PlayerPosition.ATTACKER)
        );

        saveTeam(
            createTeam(
                "La Roja",
                "Espagne",
                "Sélection réputée pour son jeu de possession."
            ),
            createPlayer("Unai Simón", "Espagne", PlayerPosition.GOALKEEPER),
            createPlayer("Dani Carvajal", "Espagne", PlayerPosition.DEFENDER),
            createPlayer("Aymeric Laporte", "Espagne", PlayerPosition.DEFENDER),
            createPlayer("Pedri", "Espagne", PlayerPosition.MIDFIELDER),
            createPlayer("Lamine Yamal", "Espagne", PlayerPosition.ATTACKER),
            createPlayer("Nico Williams", "Espagne", PlayerPosition.ATTACKER)
        );

        saveTeam(
            createTeam(
                "Three Lions",
                "Angleterre",
                "Sélection championne du monde en 1966."
            ),
            createPlayer("Jordan Pickford", "Angleterre", PlayerPosition.GOALKEEPER),
            createPlayer("John Stones", "Angleterre", PlayerPosition.DEFENDER),
            createPlayer("Kyle Walker", "Angleterre", PlayerPosition.DEFENDER),
            createPlayer("Jude Bellingham", "Angleterre", PlayerPosition.MIDFIELDER),
            createPlayer("Harry Kane", "Angleterre", PlayerPosition.ATTACKER),
            createPlayer("Bukayo Saka", "Angleterre", PlayerPosition.ATTACKER)
        );

        saveTeam(
            createTeam(
                "Die Mannschaft",
                "Allemagne",
                "Sélection historique aux quatre Coupes du monde."
            ),
            createPlayer("Manuel Neuer", "Allemagne", PlayerPosition.GOALKEEPER),
            createPlayer("Antonio Rüdiger", "Allemagne", PlayerPosition.DEFENDER),
            createPlayer("Jonathan Tah", "Allemagne", PlayerPosition.DEFENDER),
            createPlayer("Florian Wirtz", "Allemagne", PlayerPosition.MIDFIELDER),
            createPlayer("Kai Havertz", "Allemagne", PlayerPosition.ATTACKER),
            createPlayer("Niclas Füllkrug", "Allemagne", PlayerPosition.ATTACKER)
        );

        saveTeam(
            createTeam(
                "Squadra Azzurra",
                "Italie",
                "Sélection célèbre pour sa rigueur défensive."
            ),
            createPlayer("Gianluigi Donnarumma", "Italie", PlayerPosition.GOALKEEPER),
            createPlayer("Alessandro Bastoni", "Italie", PlayerPosition.DEFENDER),
            createPlayer("Federico Dimarco", "Italie", PlayerPosition.DEFENDER),
            createPlayer("Nicolò Barella", "Italie", PlayerPosition.MIDFIELDER),
            createPlayer("Federico Chiesa", "Italie", PlayerPosition.ATTACKER),
            createPlayer("Gianluca Scamacca", "Italie", PlayerPosition.ATTACKER)
        );

        saveTeam(
            createTeam(
                "Oranje",
                "Pays-Bas",
                "Sélection historiquement associée au football total."
            ),
            createPlayer("Bart Verbruggen", "Pays-Bas", PlayerPosition.GOALKEEPER),
            createPlayer("Virgil van Dijk", "Pays-Bas", PlayerPosition.DEFENDER),
            createPlayer("Matthijs de Ligt", "Pays-Bas", PlayerPosition.DEFENDER),
            createPlayer("Frenkie de Jong", "Pays-Bas", PlayerPosition.MIDFIELDER),
            createPlayer("Cody Gakpo", "Pays-Bas", PlayerPosition.ATTACKER),
            createPlayer("Memphis Depay", "Pays-Bas", PlayerPosition.ATTACKER)
        );

        saveTeam(
            createTeam(
                "Les Lions de l'Atlas",
                "Maroc",
                "Première sélection africaine demi-finaliste d'une Coupe du monde."
            ),
            createPlayer("Yassine Bounou", "Maroc", PlayerPosition.GOALKEEPER),
            createPlayer("Achraf Hakimi", "Maroc", PlayerPosition.DEFENDER),
            createPlayer("Noussair Mazraoui", "Maroc", PlayerPosition.DEFENDER),
            createPlayer("Sofyan Amrabat", "Maroc", PlayerPosition.MIDFIELDER),
            createPlayer("Brahim Díaz", "Maroc", PlayerPosition.ATTACKER),
            createPlayer("Youssef En-Nesyri", "Maroc", PlayerPosition.ATTACKER)
        );

        log.info("Database initialization completed");
    }
}
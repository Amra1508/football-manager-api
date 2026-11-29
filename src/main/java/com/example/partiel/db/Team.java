package com.example.partiel.db;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.OneToMany;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = DatabaseDescriptor.Tables.TEAM)
@Getter
@Setter
@RequiredArgsConstructor
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = DatabaseDescriptor.Sequences.TEAM)
    @SequenceGenerator(name = DatabaseDescriptor.Sequences.TEAM, sequenceName = DatabaseDescriptor.Sequences.TEAM, allocationSize = 1)
    @Column(name = DatabaseDescriptor.TeamColumns.ID)
    private Long id;

    @Column(name = DatabaseDescriptor.TeamColumns.NAME, nullable = false)
    private String name;

    @Column(name = DatabaseDescriptor.TeamColumns.COUNTRY, length = 1000)
    private String country;

    @Column(name = DatabaseDescriptor.TeamColumns.DESCRIPTION, nullable = false)
    private String description;

    @Column(name = DatabaseDescriptor.TeamColumns.CREATION_DATE, nullable = false)
    private String creationDate;

    @Column(name = DatabaseDescriptor.TeamColumns.LAST_MODIFIED, nullable = false)
    private String lastModified;

    @OneToMany(
        mappedBy = "team",
        cascade = CascadeType.ALL,
        fetch = FetchType.LAZY
    )
    private List<Player> players = new ArrayList<>();

    public void addPlayer(Player player) {
        players.add(player);
        player.setTeam(this);
    }

    public void removePlayer(Player player) {
        players.remove(player);
        player.setTeam(null);
    }

    @PrePersist
    protected void onCreate() {
        creationDate = String.valueOf(ZonedDateTime.now(ZoneId.of("GMT+1")).toEpochSecond());
        lastModified = String.valueOf(ZonedDateTime.now(ZoneId.of("GMT+1")).toEpochSecond());
    }

    @PreUpdate
    protected void onUpdate() {
        lastModified = String.valueOf(ZonedDateTime.now(ZoneId.of("GMT+1")).toEpochSecond());
    }
}
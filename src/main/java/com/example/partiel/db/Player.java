package com.example.partiel.db;

import java.time.ZoneId;
import java.time.ZonedDateTime;

import com.example.partiel.models.utils.PlayerPosition;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.FetchType;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = DatabaseDescriptor.Tables.PLAYER)
@Getter
@Setter
@RequiredArgsConstructor
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = DatabaseDescriptor.Sequences.PLAYER)
    @SequenceGenerator(name = DatabaseDescriptor.Sequences.PLAYER, sequenceName = DatabaseDescriptor.Sequences.PLAYER, allocationSize = 1)
    @Column(name = DatabaseDescriptor.PlayerColumns.ID)
    private Long id;

    @Column(name = DatabaseDescriptor.PlayerColumns.NAME, nullable = false)
    private String name;

    @Column(name = DatabaseDescriptor.PlayerColumns.COUNTRY, length = 1000)
    private String country;

    @Enumerated(EnumType.STRING)
    @Column(name = DatabaseDescriptor.PlayerColumns.POSITION, nullable = false)
    private PlayerPosition position;

    @Column(name = DatabaseDescriptor.PlayerColumns.CREATION_DATE, nullable = false)
    private String creationDate;

    @Column(name = DatabaseDescriptor.PlayerColumns.LAST_MODIFIED, nullable = false)
    private String lastModified;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = DatabaseDescriptor.PlayerColumns.TEAM_ID,
        nullable = false
    )
    private Team team;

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
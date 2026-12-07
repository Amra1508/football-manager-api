package com.example.partiel.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = DatabaseDescriptor.Tables.COMPETITION)
@Getter
@Setter
@RequiredArgsConstructor
public class Competition {

    @Id
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = DatabaseDescriptor.Sequences.COMPETITION
    )
    @SequenceGenerator(
        name = DatabaseDescriptor.Sequences.COMPETITION,
        sequenceName = DatabaseDescriptor.Sequences.COMPETITION,
        allocationSize = 1
    )
    @Column(name = DatabaseDescriptor.CompetitionColumns.ID)
    private Long id;

    @Column(name = DatabaseDescriptor.CompetitionColumns.NAME)
    private String name;

}
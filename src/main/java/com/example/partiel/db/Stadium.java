package com.example.partiel.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.RequiredArgsConstructor;

@Entity
@Table(name = DatabaseDescriptor.Tables.STADIUM)
@Getter
@Setter
@RequiredArgsConstructor
public class Stadium {

    @Id
    @GeneratedValue(
        strategy = GenerationType.SEQUENCE,
        generator = DatabaseDescriptor.Sequences.STADIUM
    )
    @SequenceGenerator(
        name = DatabaseDescriptor.Sequences.STADIUM,
        sequenceName = DatabaseDescriptor.Sequences.STADIUM,
        allocationSize = 1
    )
    @Column(name = DatabaseDescriptor.StadiumColumns.ID)
    private Long id;

    @Column(name = DatabaseDescriptor.StadiumColumns.NAME)
    private String name;

    @Column(name = DatabaseDescriptor.StadiumColumns.CAPACITY)
    private Integer capacity;

}
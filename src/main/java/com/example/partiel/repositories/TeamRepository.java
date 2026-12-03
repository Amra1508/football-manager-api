package com.example.partiel.repositories;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.partiel.db.Team;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long>{

    @Query("""
            SELECT t FROM Team t
            WHERE (:search IS NULL OR TRIM(:search) = '' OR LOWER(TRIM(name))
            LIKE LOWER(CONCAT('%', TRIM(:search), '%')))
        """)
    Page<Team> listTeams(@Param("search") String search, Pageable pageable);

    @Query("""
            SELECT t FROM Team t
            LEFT OUTER JOIN FETCH t.players as players
            WHERE t.id = :id
        """)
    Optional<Team> findById(@Param("id") Long id);

}

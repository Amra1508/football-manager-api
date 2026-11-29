package com.example.partiel.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.partiel.db.Team;

@Repository
public interface TeamRepository extends JpaRepository<Team, Long>{

}

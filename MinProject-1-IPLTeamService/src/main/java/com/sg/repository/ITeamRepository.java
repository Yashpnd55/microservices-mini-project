package com.sg.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sg.entity.Team;

@Repository
public interface ITeamRepository extends JpaRepository<Team, Integer>{
	
	public Optional<Team> findByTeamName(String teamTeamName);

}

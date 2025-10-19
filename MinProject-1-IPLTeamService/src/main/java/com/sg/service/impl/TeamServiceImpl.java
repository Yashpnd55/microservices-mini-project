package com.sg.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sg.entity.Team;
import com.sg.repository.ITeamRepository;
import com.sg.service.ITeamService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class TeamServiceImpl implements ITeamService {
	
	@Autowired
	private ITeamRepository teamRepository;

	@Override
	public String registerTeam(Team team) {
		log.debug("Inside registerTeam() service method");
		Optional<Team> teamExist = this.teamRepository.findByTeamName(team.getTeamName());		
		if(teamExist.isPresent()) return "Team already exist";		
		Team newTeam = this.teamRepository.save(team);
		return "Team with id: "+ newTeam.getTeamId() + " registered successfully";
	}

	@Override
	public List<Team> findAllTeams() {
		log.debug("Inside findAllTeams() service method");
		return this.teamRepository.findAll();
	}

	@Override
	public Optional<Team> findTeamById(Integer id) {
		log.debug("Inside findTeamById() service method");
		Optional<Team> teamExist = this.teamRepository.findById(id);		
		if(teamExist.isPresent()) return teamExist;
		return Optional.empty();
	}

	@Override
	public String deleteTeamById(Integer id) {
		log.debug("Inside deleteTeamById() service method");
		Optional<Team> teamExist = this.teamRepository.findById(id);		
		if(teamExist.isPresent()) {
			this.teamRepository.deleteById(id);
			return "Team with id: "+ id + " deleted successfully";
		}
		return "Team with id: "+ id + " does not exist";
	}

}

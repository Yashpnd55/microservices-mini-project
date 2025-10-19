package com.sg.service;

import java.util.List;
import java.util.Optional;

import com.sg.entity.Team;

public interface ITeamService {
	
	public String registerTeam(Team team);
	public List<Team> findAllTeams();
	public Optional<Team> findTeamById(Integer id);
	public String deleteTeamById(Integer id);

}

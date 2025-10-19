package com.sg.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sg.entity.Team;
import com.sg.service.ITeamService;

import lombok.extern.slf4j.Slf4j;

@RestController()
@RequestMapping("/team")
@Slf4j
public class TeamController {
	
	@Autowired
	private ITeamService teamService;
	
	@PostMapping("/register")
	public ResponseEntity<String> registerTeam(@RequestBody Team team) {
		log.info("TeamController.registerTeam()");
		String msg = this.teamService.registerTeam(team);
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Team>> findAllTeam() {
		log.info("TeamController.findAllTeam()");
		List<Team> allTeam = this.teamService.findAllTeams(); 
		return new ResponseEntity<>(allTeam, HttpStatus.OK);
	}
	
	@GetMapping("/findById/{id}")
	public ResponseEntity<Team> findTeamById(@PathVariable("id") Integer id) {
		log.info("TeamController.findTeamById()");
		Optional<Team> team = this.teamService.findTeamById(id);
		if(team.isPresent()) return new ResponseEntity<>(team.get(), HttpStatus.OK);
		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<String> deleteTeamById(@PathVariable("id") Integer id) {
		log.info("TeamController.deleteTeamById()");
		String msg = this.teamService.deleteTeamById(id);
		return new ResponseEntity<>(msg, HttpStatus.OK);
	}

}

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

import com.sg.dto.PlayerResponse;
import com.sg.entity.Player;
import com.sg.service.IPlayerService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/player")
@Slf4j
public class PlayerController {
	
	@Autowired
	private IPlayerService playerService;
	
	@PostMapping("/save")
	@CircuitBreaker(name = "IPLPlayerService", fallbackMethod = "fallbackSavePlayer")
	public ResponseEntity<String> savePlayer(@RequestBody Player player) {
		log.info("PlayerController.savePlayer() inside controller!!");
		String msg = this.playerService.savePlayer(player);	
		switch(msg) {
			case "SUCCESS":
				return new ResponseEntity<>("Player registered successfully!!", HttpStatus.CREATED);
			case "NOT FOUND":
				return new ResponseEntity<>("Player not found!!", HttpStatus.NOT_FOUND);
			case "ERROR":
				return new ResponseEntity<>("Server Error!!", HttpStatus.INTERNAL_SERVER_ERROR);				
			default:
				return new ResponseEntity<>("Something went wrong!!", HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	public ResponseEntity<Object> fallbackSavePlayer(Player player, Throwable ex) {
		log.info("Fallback method for dsavePlayer with players details:: "+player.toString());
		return new ResponseEntity<>("IPLTeamService is down " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@GetMapping("/getAllPlayers")
	@CircuitBreaker(name = "IPLPlayerService", fallbackMethod = "fallbackGetAllPlayers")
	public ResponseEntity<List<PlayerResponse>> getAllPlayers() {
		log.info("PlayerController.getAllPlayers() inside controller!!");
		List<PlayerResponse> responses = this.playerService.getAllPlayers();		
		return new ResponseEntity<List<PlayerResponse>>(responses, HttpStatus.OK);
	}
	
	public ResponseEntity<Object> fallbackGetAllPlayers(Throwable ex) {
		log.info("Fallback method for getAllPlayers");
		return new ResponseEntity<>("IPLTeamService is down " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@GetMapping("/getPlayer/{id}")
	@CircuitBreaker(name = "IPLPlayerService", fallbackMethod = "fallbackGetPlayer")
	public ResponseEntity<PlayerResponse> getPlayer(@PathVariable("id") Integer id) {
		log.info("PlayerController.getPlayer() inside controller!!");
		Optional<PlayerResponse> player = this.playerService.getById(id);
		if(player.isEmpty()) return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		return new ResponseEntity<PlayerResponse>(player.get(), HttpStatus.OK);
	}
	
	public ResponseEntity<Object> fallbackGetPlayer(Integer id, Throwable ex) {
		log.info("Fallback method for getPlayer with id:: "+id);
		return new ResponseEntity<>("IPLTeamService is down " + ex.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deletePlayer(@PathVariable("id") Integer id) {
		log.info("PlayerController.deletePlayer() inside controller!!");
		String msg = this.playerService.removePlayer(id);
		return new ResponseEntity<String>(msg, HttpStatus.OK);		
	}

}

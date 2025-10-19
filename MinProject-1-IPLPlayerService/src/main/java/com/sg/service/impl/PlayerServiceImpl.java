package com.sg.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.sg.client.ITeamService;
import com.sg.dto.PlayerResponse;
import com.sg.dto.Team;
import com.sg.entity.Player;
import com.sg.repository.IPlayerRepository;
import com.sg.service.IPlayerService;

import feign.FeignException;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class PlayerServiceImpl implements IPlayerService {
	
	@Autowired
	private IPlayerRepository playerRepository;
	
	@Autowired
	private ITeamService client;

	@Override
	public String savePlayer(Player player) {
		try {
			log.debug("Inside savePlayer() service method");
			Team team = this.client.getTeamById(player.getTeamId());
			log.info("Team data fetched from team service: {}", team.toString());
			this.playerRepository.save(player);
			return "SUCCESS";
		} catch (FeignException.NotFound e) {
			e.printStackTrace();
			throw e;
		}
		  catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}

	@Override
	public List<PlayerResponse> getAllPlayers() {
		log.debug("Inside getAllPlayers() service method");
		List<Player> players = this.playerRepository.findAll();
		List<PlayerResponse> responses = players.stream()
				.map(p -> {
					Team team = this.client.getTeamById(p.getTeamId());
					log.info("Team data fetched from team service: {}", team.toString());
					return new PlayerResponse(p.getPlayerId(), p.getPlayerName(), p.getPlayerRole(), p.getPlayerAge(), team);
				})
				.collect(Collectors.toList());
		log.info("Data added into response after stream operation:: "+ responses.toString());
		return responses;
	}

	@Override
	public Optional<PlayerResponse> getById(Integer pId) {
		log.debug("Inside getById() service method");
		Optional<Player> palyerExists = this.playerRepository.findById(pId);
		if(palyerExists.isPresent()) {
			Team team = this.client.getTeamById(palyerExists.get().getTeamId());
			log.info("Team data fetched from team service: {}", team.toString());
			PlayerResponse response = new PlayerResponse(palyerExists.get().getPlayerId(), palyerExists.get().getPlayerName(), palyerExists.get().getPlayerRole(), palyerExists.get().getPlayerAge(), team);
			return Optional.of(response);
		}
		return Optional.empty();
	}

	@Override
	public String removePlayer(Integer pId) {
		log.debug("Inside removePlayer() service method");
		Optional<Player> palyerExists = this.playerRepository.findById(pId);
		if(palyerExists.isPresent()) {
			this.playerRepository.deleteById(pId);
			return "Player with id: "+ pId + " deleted successfully";
		}
		return "Player with id: "+ pId + " does not exist";
	}

}

package com.sg.service;

import java.util.List;
import java.util.Optional;

import com.sg.dto.PlayerResponse;
import com.sg.entity.Player;

public interface IPlayerService {
	
	public String savePlayer(Player player);
	public List<PlayerResponse> getAllPlayers();
	public Optional<PlayerResponse> getById(Integer pId);
	public String removePlayer(Integer pId);

}

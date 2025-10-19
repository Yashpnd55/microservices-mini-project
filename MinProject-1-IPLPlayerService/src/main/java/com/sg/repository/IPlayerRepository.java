package com.sg.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sg.entity.Player;

@Repository
public interface IPlayerRepository extends JpaRepository<Player, Integer>{
	
	public Optional<Player> findByPlayerName(String playerName);

}

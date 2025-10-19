package com.sg.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sg.dto.Team;

@FeignClient(name="IPLTeamService")
public interface ITeamService {
	
	@GetMapping("/team/findById/{id}")
	public Team getTeamById(@PathVariable("id") Integer id);

}

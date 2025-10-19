package com.sg.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@JsonPropertyOrder({ "pid", "pname", "prole", "page", "pteam" })
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlayerResponse {
	
	private Integer pId;
	private String pName;
	private String pRole;
	private Integer pAge;
	private Team pTeam;

}

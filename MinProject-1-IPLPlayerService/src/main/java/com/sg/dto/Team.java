package com.sg.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Team {
	
	private Integer teamId;
	private String teamName;
	private String teamOwner;
	private String state;

}

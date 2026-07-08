package com.multiappklyxty.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseApplicationDTO {

	private Integer ownerId;

	private Integer applicationId;

	private Integer applicationStatus;
	
	private Integer nextOrPrevious;
}


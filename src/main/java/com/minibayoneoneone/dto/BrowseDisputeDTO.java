package com.minibayoneoneone.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseDisputeDTO {

	private Integer ownerId;

	private Integer disputeId;

	private Integer disputeStatus;
	
	private Integer nextOrPrevious;
}


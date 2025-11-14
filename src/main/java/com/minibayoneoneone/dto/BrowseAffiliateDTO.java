package com.minibayoneoneone.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAffiliateDTO {

	private Integer ownerId;

	private Integer affiliateId;

	private Integer affiliateStatus;
	
	private Integer nextOrPrevious;
}


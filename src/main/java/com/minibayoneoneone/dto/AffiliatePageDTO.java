package com.minibayoneoneone.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class AffiliatePageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<AffiliateDTO> affiliates;
}






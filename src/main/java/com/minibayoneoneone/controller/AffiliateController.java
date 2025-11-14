package com.minibayoneoneone.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.ZoneId;


import com.minibayoneoneone.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.minibayoneoneone.domain.Affiliate;
import com.minibayoneoneone.dto.AffiliateDTO;
import com.minibayoneoneone.dto.AffiliateSearchDTO;
import com.minibayoneoneone.dto.AffiliatePageDTO;
import com.minibayoneoneone.service.AffiliateService;
import com.minibayoneoneone.dto.common.RequestDTO;
import com.minibayoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/affiliate")
@RestController
public class AffiliateController {

	private final static Logger logger = LoggerFactory.getLogger(AffiliateController.class);

	@Autowired
	AffiliateService affiliateService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<Affiliate> getAll() {

		List<Affiliate> affiliates = affiliateService.findAll();
		
		return affiliates;	
	}

	@GetMapping(value = "/{affiliateId}")
	@ResponseBody
	public AffiliateDTO getAffiliate(@PathVariable Integer affiliateId) {
		
		return (affiliateService.getAffiliateDTOById(affiliateId));
	}

 	@RequestMapping(value = "/addAffiliate", method = RequestMethod.POST)
	public ResponseEntity<?> addAffiliate(@RequestBody AffiliateDTO affiliateDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = affiliateService.addAffiliate(affiliateDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/affiliates")
	public ResponseEntity<AffiliatePageDTO> getAffiliates(AffiliateSearchDTO affiliateSearchDTO) {
 
		return affiliateService.getAffiliates(affiliateSearchDTO);
	}	

	@RequestMapping(value = "/updateAffiliate", method = RequestMethod.POST)
	public ResponseEntity<?> updateAffiliate(@RequestBody AffiliateDTO affiliateDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = affiliateService.updateAffiliate(affiliateDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}





}

package com.minibayoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayoneoneone.domain.Affiliate;
import com.minibayoneoneone.dto.AffiliateDTO;
import com.minibayoneoneone.dto.AffiliateSearchDTO;
import com.minibayoneoneone.dto.AffiliatePageDTO;
import com.minibayoneoneone.dto.AffiliateConvertCriteriaDTO;
import com.minibayoneoneone.service.GenericService;
import com.minibayoneoneone.dto.common.RequestDTO;
import com.minibayoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AffiliateService extends GenericService<Affiliate, Integer> {

	List<Affiliate> findAll();

	ResultDTO addAffiliate(AffiliateDTO affiliateDTO, RequestDTO requestDTO);

	ResultDTO updateAffiliate(AffiliateDTO affiliateDTO, RequestDTO requestDTO);

    Page<Affiliate> getAllAffiliates(Pageable pageable);

    Page<Affiliate> getAllAffiliates(Specification<Affiliate> spec, Pageable pageable);

	ResponseEntity<AffiliatePageDTO> getAffiliates(AffiliateSearchDTO affiliateSearchDTO);
	
	List<AffiliateDTO> convertAffiliatesToAffiliateDTOs(List<Affiliate> affiliates, AffiliateConvertCriteriaDTO convertCriteria);

	AffiliateDTO getAffiliateDTOById(Integer affiliateId);



	
}

package com.minibayoneoneone.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import com.minibayoneoneone.dao.GenericDAO;
import com.minibayoneoneone.service.GenericService;
import com.minibayoneoneone.service.impl.GenericServiceImpl;
import com.minibayoneoneone.dao.AffiliateDAO;
import com.minibayoneoneone.domain.Affiliate;
import com.minibayoneoneone.dto.AffiliateDTO;
import com.minibayoneoneone.dto.AffiliateSearchDTO;
import com.minibayoneoneone.dto.AffiliatePageDTO;
import com.minibayoneoneone.dto.AffiliateConvertCriteriaDTO;
import com.minibayoneoneone.dto.common.RequestDTO;
import com.minibayoneoneone.dto.common.ResultDTO;
import com.minibayoneoneone.service.AffiliateService;
import com.minibayoneoneone.util.ControllerUtils;


@Service
public class AffiliateServiceImpl extends GenericServiceImpl<Affiliate, Integer> implements AffiliateService {

    private final static Logger logger = LoggerFactory.getLogger(AffiliateServiceImpl.class);

	@Autowired
	AffiliateDAO affiliateDao;

	

	@Override
	public GenericDAO<Affiliate, Integer> getDAO() {
		return (GenericDAO<Affiliate, Integer>) affiliateDao;
	}
	
	public List<Affiliate> findAll () {
		List<Affiliate> affiliates = affiliateDao.findAll();
		
		return affiliates;	
		
	}

	public ResultDTO addAffiliate(AffiliateDTO affiliateDTO, RequestDTO requestDTO) {

		Affiliate affiliate = new Affiliate();

		affiliate.setAffiliateId(affiliateDTO.getAffiliateId());

		affiliate.setName(affiliateDTO.getName());

		affiliate.setReferralCode(affiliateDTO.getReferralCode());

		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
		
		affiliate = affiliateDao.save(affiliate);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<Affiliate> getAllAffiliates(Pageable pageable) {
		return affiliateDao.findAll(pageable);
	}

	public Page<Affiliate> getAllAffiliates(Specification<Affiliate> spec, Pageable pageable) {
		return affiliateDao.findAll(spec, pageable);
	}

	public ResponseEntity<AffiliatePageDTO> getAffiliates(AffiliateSearchDTO affiliateSearchDTO) {
	
			Integer affiliateId = affiliateSearchDTO.getAffiliateId(); 
 			String name = affiliateSearchDTO.getName(); 
 			String referralCode = affiliateSearchDTO.getReferralCode(); 
 			String sortBy = affiliateSearchDTO.getSortBy();
			String sortOrder = affiliateSearchDTO.getSortOrder();
			String searchQuery = affiliateSearchDTO.getSearchQuery();
			Integer page = affiliateSearchDTO.getPage();
			Integer size = affiliateSearchDTO.getSize();

	        Specification<Affiliate> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, affiliateId, "affiliateId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, name, "name"); 
			
			spec = ControllerUtils.andIfNecessary(spec, referralCode, "referralCode"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("name")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("referralCode")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<Affiliate> affiliates = this.getAllAffiliates(spec, pageable);
		
		//System.out.println(String.valueOf(affiliates.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(affiliates.getTotalPages()));
		
		List<Affiliate> affiliatesList = affiliates.getContent();
		
		AffiliateConvertCriteriaDTO convertCriteria = new AffiliateConvertCriteriaDTO();
		List<AffiliateDTO> affiliateDTOs = this.convertAffiliatesToAffiliateDTOs(affiliatesList,convertCriteria);
		
		AffiliatePageDTO affiliatePageDTO = new AffiliatePageDTO();
		affiliatePageDTO.setAffiliates(affiliateDTOs);
		affiliatePageDTO.setTotalElements(affiliates.getTotalElements());
		return ResponseEntity.ok(affiliatePageDTO);
	}

	public List<AffiliateDTO> convertAffiliatesToAffiliateDTOs(List<Affiliate> affiliates, AffiliateConvertCriteriaDTO convertCriteria) {
		
		List<AffiliateDTO> affiliateDTOs = new ArrayList<AffiliateDTO>();
		
		for (Affiliate affiliate : affiliates) {
			affiliateDTOs.add(convertAffiliateToAffiliateDTO(affiliate,convertCriteria));
		}
		
		return affiliateDTOs;

	}
	
	public AffiliateDTO convertAffiliateToAffiliateDTO(Affiliate affiliate, AffiliateConvertCriteriaDTO convertCriteria) {
		
		AffiliateDTO affiliateDTO = new AffiliateDTO();

		affiliateDTO.setAffiliateId(affiliate.getAffiliateId());

		affiliateDTO.setName(affiliate.getName());

		affiliateDTO.setReferralCode(affiliate.getReferralCode());
		
		return affiliateDTO;
	}

	public ResultDTO updateAffiliate(AffiliateDTO affiliateDTO, RequestDTO requestDTO) {
		
		Affiliate affiliate = affiliateDao.getById(affiliateDTO.getAffiliateId());
		
		affiliate.setAffiliateId(ControllerUtils.setValue(affiliate.getAffiliateId(), affiliateDTO.getAffiliateId()));
		
		affiliate.setName(ControllerUtils.setValue(affiliate.getName(), affiliateDTO.getName()));
		
		affiliate.setReferralCode(ControllerUtils.setValue(affiliate.getReferralCode(), affiliateDTO.getReferralCode()));

        affiliate = affiliateDao.save(affiliate);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public AffiliateDTO getAffiliateDTOById(Integer affiliateId) {
	
		Affiliate affiliate = affiliateDao.getById(affiliateId);
		
		AffiliateConvertCriteriaDTO convertCriteria = new AffiliateConvertCriteriaDTO();
		return(this.convertAffiliateToAffiliateDTO(affiliate,convertCriteria));
	}

}

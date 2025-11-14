package com.minibayoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayoneoneone.domain.Dispute;
import com.minibayoneoneone.dto.DisputeDTO;
import com.minibayoneoneone.dto.DisputeSearchDTO;
import com.minibayoneoneone.dto.DisputePageDTO;
import com.minibayoneoneone.dto.DisputeConvertCriteriaDTO;
import com.minibayoneoneone.service.GenericService;
import com.minibayoneoneone.dto.common.RequestDTO;
import com.minibayoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface DisputeService extends GenericService<Dispute, Integer> {

	List<Dispute> findAll();

	ResultDTO addDispute(DisputeDTO disputeDTO, RequestDTO requestDTO);

	ResultDTO updateDispute(DisputeDTO disputeDTO, RequestDTO requestDTO);

    Page<Dispute> getAllDisputes(Pageable pageable);

    Page<Dispute> getAllDisputes(Specification<Dispute> spec, Pageable pageable);

	ResponseEntity<DisputePageDTO> getDisputes(DisputeSearchDTO disputeSearchDTO);
	
	List<DisputeDTO> convertDisputesToDisputeDTOs(List<Dispute> disputes, DisputeConvertCriteriaDTO convertCriteria);

	DisputeDTO getDisputeDTOById(Integer disputeId);



	
}

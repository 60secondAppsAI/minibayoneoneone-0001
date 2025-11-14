package com.minibayoneoneone.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.minibayoneoneone.domain.Inventory;
import com.minibayoneoneone.dto.InventoryDTO;
import com.minibayoneoneone.dto.InventorySearchDTO;
import com.minibayoneoneone.dto.InventoryPageDTO;
import com.minibayoneoneone.dto.InventoryConvertCriteriaDTO;
import com.minibayoneoneone.service.GenericService;
import com.minibayoneoneone.dto.common.RequestDTO;
import com.minibayoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface InventoryService extends GenericService<Inventory, Integer> {

	List<Inventory> findAll();

	ResultDTO addInventory(InventoryDTO inventoryDTO, RequestDTO requestDTO);

	ResultDTO updateInventory(InventoryDTO inventoryDTO, RequestDTO requestDTO);

    Page<Inventory> getAllInventorys(Pageable pageable);

    Page<Inventory> getAllInventorys(Specification<Inventory> spec, Pageable pageable);

	ResponseEntity<InventoryPageDTO> getInventorys(InventorySearchDTO inventorySearchDTO);
	
	List<InventoryDTO> convertInventorysToInventoryDTOs(List<Inventory> inventorys, InventoryConvertCriteriaDTO convertCriteria);

	InventoryDTO getInventoryDTOById(Integer inventoryId);



	
}

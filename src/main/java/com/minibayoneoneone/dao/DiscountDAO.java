package com.minibayoneoneone.dao;

import java.util.List;
import java.util.Date;

import com.minibayoneoneone.dao.GenericDAO;
import com.minibayoneoneone.domain.Discount;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface DiscountDAO extends GenericDAO<Discount, Integer> {
  
	List<Discount> findAll();
	


}


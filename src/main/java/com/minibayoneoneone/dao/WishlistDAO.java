package com.minibayoneoneone.dao;

import java.util.List;
import java.util.Date;

import com.minibayoneoneone.dao.GenericDAO;
import com.minibayoneoneone.domain.Wishlist;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface WishlistDAO extends GenericDAO<Wishlist, Integer> {
  
	List<Wishlist> findAll();
	


}


package com.accenture.lkm.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.accenture.lkm.entity.OrderEntity;

@Repository
public interface OrderDAO extends JpaRepository<OrderEntity,Integer>{

}

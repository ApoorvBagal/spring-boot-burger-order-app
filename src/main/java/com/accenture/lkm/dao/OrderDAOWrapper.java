package com.accenture.lkm.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.accenture.lkm.beans.OrderBean;
import com.accenture.lkm.entity.OrderEntity;

@Repository
public class OrderDAOWrapper {
	
	@Autowired
	OrderDAO od;
	
	public String placeOrder(OrderBean ob) {
		OrderEntity oe = new OrderEntity();
		BeanUtils.copyProperties(ob, oe);
		OrderEntity addedOrder = od.save(oe);
		return "order placed with id:" + addedOrder.getOrderId() + "and price:" + addedOrder.getPrice();
	}
	
	public List<OrderBean> getAllOrders() {
	    List<OrderEntity> entities = od.findAll();

	    return entities.stream().map(entity -> {
	        OrderBean bean = new OrderBean();
	        BeanUtils.copyProperties(entity, bean);
	        return bean;
	    }).toList();
	}
	
	public OrderBean getById(int id) {
		
		OrderEntity entity = od.findById(id)
	            .orElseThrow(() -> new RuntimeException("Order not found"));

	    OrderBean bean = new OrderBean();
	    BeanUtils.copyProperties(entity, bean);
	    return bean;
	}
	
	public OrderEntity findEntityById(int id) {
	    return od.findById(id)
	             .orElseThrow(() -> new RuntimeException("Order not found: " + id));
	}
	
	public void deleteOrder(int id) {
	    od.deleteById(id);
	}
	
	public OrderEntity updateOrder(OrderEntity entity) {
	    return od.save(entity);
	}


}

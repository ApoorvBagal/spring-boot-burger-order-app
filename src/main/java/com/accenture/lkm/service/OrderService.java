package com.accenture.lkm.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.accenture.lkm.beans.OrderBean;

@Service
public interface OrderService {
	public String addOrder(OrderBean ob);
	public List<OrderBean> getAllOrders();
	public OrderBean getById(int id);
	public String deleteOrder(int id);
	public OrderBean updateOrder(int id, OrderBean ob);

}

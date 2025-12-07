package com.accenture.lkm.service;

import java.util.List;
import java.util.Map;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.accenture.lkm.beans.OrderBean;
import com.accenture.lkm.dao.OrderDAOWrapper;
import com.accenture.lkm.entity.OrderEntity;
import com.accenture.lkm.exceptions.BurgerNameNotFoundException;
import com.accenture.lkm.exceptions.OrderIdNotFoundException;

@Service
public class OrderServiceImpl implements OrderService{
	
	@Autowired
	OrderDAOWrapper odw;
	
	private static final Map<String, Double> PRICE_MAP = Map.of(
	        "veg burger", 50.0,
	        "cheese burger", 60.0,
	        "chicken burger", 80.0
	    );
	
	@Override
	public String addOrder(OrderBean ob) {
		Double unitPrice = PRICE_MAP.get(ob.getBurgerName());

        if (unitPrice == null) {
            throw new BurgerNameNotFoundException("burger doesn't exist");
        }

        // Calculate order price
        ob.setPrice(unitPrice * ob.getQuantity());

        return odw.placeOrder(ob);
	}
	
	@Override
	public List<OrderBean> getAllOrders() {
	    List<OrderBean> beans = odw.getAllOrders();

	    return beans.stream().map(entity -> {
	        OrderBean bean = new OrderBean();
	        BeanUtils.copyProperties(entity, bean);
	        return bean;
	    }).toList();
	}
	
	@Override
	public OrderBean getById(int id) {

	    OrderBean entity = odw.getById(id);
	    if (entity==null) {
	    	throw new OrderIdNotFoundException("order not found");
	    }
	    
	    OrderBean bean = new OrderBean();
	    BeanUtils.copyProperties(entity, bean);

	    return bean;
	}
	
	@Override
	public String deleteOrder(int id) {

	    OrderEntity entity = odw.findEntityById(id); // We'll add this helper

	    odw.deleteOrder(id);

	    return "Order deleted with id: " + id;
	}
	
	@Override
	public OrderBean updateOrder(int id, OrderBean ob) {

	    // Fetch existing order
	    OrderEntity existing = odw.findEntityById(id);

	    // Lookup price from HashMap
	    Double unitPrice = PRICE_MAP.get(ob.getBurgerName());
	    if (unitPrice == null) {
	        throw new BurgerNameNotFoundException("burger doesn't exist");
	    }

	    // Update fields
	    existing.setBurgerName(ob.getBurgerName());
	    existing.setQuantity(ob.getQuantity());
	    existing.setPrice(unitPrice * ob.getQuantity());

	    // Save updated
	    OrderEntity updated = odw.updateOrder(existing);

	    // Convert entity → bean
	    OrderBean bean = new OrderBean();
	    BeanUtils.copyProperties(updated, bean);

	    return bean;
	}




}

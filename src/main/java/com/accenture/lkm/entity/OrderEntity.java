package com.accenture.lkm.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class OrderEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Integer orderId;
	private String burgerName;
	private Integer quantity;
	private Double price;
	
	public OrderEntity() {
		super();
	}

	public OrderEntity(Integer orderId, String burgerName, Integer quantity, Double price) {
		super();
		this.orderId = orderId;
		this.burgerName = burgerName;
		this.quantity = quantity;
		this.price = price;
	}

	public Integer getOrderId() {
		return orderId;
	}

	public void setOrderId(Integer orderId) {
		this.orderId = orderId;
	}

	public String getBurgerName() {
		return burgerName;
	}

	public void setBurgerName(String burgerName) {
		this.burgerName = burgerName;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}
	@Override
	public String toString() {
		return "OrderEntity [orderId=" + orderId + ", burgerName=" + burgerName + ", quantity=" + quantity + ", price="
				+ price + "]";
	}
	
}

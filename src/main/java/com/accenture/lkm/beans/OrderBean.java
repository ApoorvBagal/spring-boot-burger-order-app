package com.accenture.lkm.beans;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;

public class OrderBean {
	
	private Integer orderId;
	@NotEmpty(message="please enter burger name")
	private String burgerName;
	@Min(value = 1, message="invalid quantity")
	@Max(value=10, message="you can buy maximum 10 burgers")
	private Integer quantity;
	private Double price;
	public OrderBean() {
		super();
		// TODO Auto-generated constructor stub
	}
	public OrderBean(Integer orderId, @NotEmpty(message = "please enter burger name") String burgerName,
			@Min(value = 1, message = "invalid quantity") @Max(value = 10, message = "you can buy maximum 10 burgers") Integer quantity,
			Double price) {
		super();
		this.orderId = orderId;
		this.burgerName = burgerName;
		this.quantity = quantity;
		this.price = price;
	}
	
	public OrderBean(@NotEmpty(message = "please enter burger name") String burgerName,
			@Min(value = 1, message = "invalid quantity") @Max(value = 10, message = "you can buy maximum 10 burgers") Integer quantity) {
		super();
		this.burgerName = burgerName;
		this.quantity = quantity;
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
		return "OrderBean [orderId=" + orderId + ", burgerName=" + burgerName + ", quantity=" + quantity + ", price="
				+ price + "]";
	}
	
	
	
}

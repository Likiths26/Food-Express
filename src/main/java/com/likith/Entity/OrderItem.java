package com.likith.Entity;

import org.hibernate.generator.values.GeneratedValues;

import jakarta.annotation.Generated;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class OrderItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int orderItemId;
	private int  orderId;
//	private int menuId;
	private int quantity;
	private double itemTotal;
	
	 @ManyToOne
	 @JoinColumn(name = "menu_id")
	private com.likith.Entity.Menu menu;
	
	public com.likith.Entity.Menu getMenu() {
		return menu;
	}
	public void setMenuItem(com.likith.Entity.Menu menu) {
		this.menu = menu;
	}
	public int getOrderItemId() {
		return orderItemId;
	}
	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
//	public int getMenuId() {
//		return menuId;
//	}
//	public void setMenuId(int menuId) {
//		this.menuId = menuId;
//	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public double getItemTotal() {
		return itemTotal;
	}
	public void setItemTotal(double itemTotal) {
		this.itemTotal = itemTotal;
	}
	public OrderItem(int orderItemId, int orderId, int quantity, double itemTotal) {
		super();
		this.orderItemId = orderItemId;
		this.orderId = orderId;
//		this.menuId = menuId;
		this.quantity = quantity;
		this.itemTotal = itemTotal;
	}
	public OrderItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "OrderItem [orderItemId=" + orderItemId + ", orderId=" + orderId + ", quantity="
				+ quantity + ", itemTotal=" + itemTotal + ", menuItem=" + menu + "]";
	}
	
	
	
	
	
}

package com.likith.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Menu {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int itemsId;
	private int restauranId;
	private String name;
	private String  description;
	private double price;
	private int isAvaliable;
	private String imgUrl;
	
//	@ManyToOne
//	@JoinColumn(name="restaurant_id")
//	private Restaurant restaurant;
//	private int itemId;

	public int getRestauranId() {
		return restauranId;
	}

	public void setRestauranId(int restauranId) {
		this.restauranId = restauranId;
	}

	
	public int getItemsId() {
		return itemsId;
	}

	public void setItemsId(int itemsId) {
		this.itemsId = itemsId;
	}
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public int getIsAvaliable() {
		return isAvaliable;
	}

	public void setIsAvaliable(int isAvaliable) {
		this.isAvaliable = isAvaliable;
	}

	public String getImgUrl() {
		return imgUrl;
	}

	public void setImgUrl(String imgUrl) {
		this.imgUrl = imgUrl;
	}

//	public Restaurant getRestaurant() {
//		return restaurant;
//	}
//
//	public void setRestaurant(Restaurant restaurant) {
//		this.restaurant = restaurant;
//	}
	
//	public int getItemId() {
//	return itemId;
//}
//
//public void setItemId(int itemId) {
//	this.itemId = itemId;
//}

	public Menu(String name, String description, double price, int isAvaliable, String imgUrl,
			int restauranId) {
		super();
		this.name = name;
		this.description = description;
		this.price = price;
		this.isAvaliable = isAvaliable;
		this.imgUrl = imgUrl;
		this.restauranId=restauranId;
	}

	public Menu(String name, String description, double price, int isAvaliable, String imgUrl) {
		super();
		this.name = name;
		this.description = description;
		this.price = price;
		this.isAvaliable = isAvaliable;
		this.imgUrl = imgUrl;
	}

	public Menu() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Menu [itemId=" + itemsId + ", name=" + name + ", description=" + description + ", price=" + price
				+ ", isAvaliable=" + isAvaliable + ", imgUrl=" + imgUrl + ", restaurant=" + restauranId + "]";
	}
	
	
	
}

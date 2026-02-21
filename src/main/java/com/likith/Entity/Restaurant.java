package com.likith.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Restaurant {
	
	@Id
	private int restaurantId;
	private String name;
	private String cuisine;
	private String address;
	private int rating;
	private String imageUrl;
	private String deliveryTime;
	private int isActive;
	private String adminUserId;
	
	
	public int getRestaurantId() {
		return restaurantId;
	}
	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCuisine() {
		return cuisine;
	}
	public void setCuisine(String cuisine) {
		this.cuisine = cuisine;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public String getDeliveryTime() {
		return deliveryTime;
	}
	public void setDeliveryTime(String deliveryTime) {
		this.deliveryTime = deliveryTime;
	}
	public int getIsActive() {
		return isActive;
	}
	public void setIsActive(int isActive) {
		this.isActive = isActive;
	}
	public String getAdminUserId() {
		return adminUserId;
	}
	public void setAdminUserId(String adminUserId) {
		this.adminUserId = adminUserId;
	}
	public Restaurant(int restaurantId, String name, String cuisine, String address, int rating, String imageUrl,
			String deliveryTime, int isActive, String adminUserId) {
		super();
		this.restaurantId = restaurantId;
		this.name = name;
		this.cuisine = cuisine;
		this.address = address;
		this.rating = rating;
		this.imageUrl = imageUrl;
		this.deliveryTime = deliveryTime;
		this.isActive = isActive;
		this.adminUserId = adminUserId;
	}
	public Restaurant() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Restaurant [RestaurantId=" + restaurantId + ", name=" + name + ", cuisine=" + cuisine + ", address="
				+ address + ", rating=" + rating + ", imageUrl=" + imageUrl + ", deliveryTime=" + deliveryTime
				+ ", isActive=" + isActive + ", adminUserId=" + adminUserId + "]";
	}
	
	
	
}

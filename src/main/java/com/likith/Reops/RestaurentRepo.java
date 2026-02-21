package com.likith.Reops;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;

import com.likith.Entity.Menu;
import com.likith.Entity.Restaurant;

@Repository
public interface RestaurentRepo extends JpaRepository<Restaurant, Integer>{
	
	Restaurant findById(int RestaurantId);
	
}

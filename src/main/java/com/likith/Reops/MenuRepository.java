package com.likith.Reops;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;

import com.likith.Entity.Menu;

@Repository
public interface MenuRepository extends CrudRepository<Menu, Integer>{

	List<Menu> findByRestauranId(int restauranId);
	Menu findByItemsId(int itemsId);
}

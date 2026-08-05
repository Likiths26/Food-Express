package com.likith.Services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.likith.Reops.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.likith.Entity.Bill;
import com.likith.Entity.Menu;
import com.likith.Entity.Restaurant;
import com.likith.Reops.MenuRepository;
import com.likith.Reops.RestaurentRepo;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class RestaurentSevices {
	
	@Autowired
	RestaurentRepo restRepo;
	
	@Autowired
	MenuRepository menuRepo;

	@Autowired
	UserRepo userRepo;

	public List<Restaurant> getAll() {
		List<Restaurant> restaurents = (List<Restaurant>)restRepo.findAll();
		return restaurents;
	}

	public List<Menu> getMenuById(int restId) {
		// TODO Auto-generated method stub
		List<Menu> menu = menuRepo.findByRestauranId(restId);
		return menu;
	}

	
	public Restaurant getById(int restId) {
		Restaurant restaurant = restRepo.findById(restId);
		return restaurant;
	}

	public Menu getItemById(int itemId) {
		
		Menu menu = menuRepo.findByItemsId(itemId);
		
		return menu;
	}

	public Bill calculateBill(double itemTotalValue) {

	    BigDecimal itemTotal = BigDecimal.valueOf(itemTotalValue);
	    Bill bill = new Bill();

	    BigDecimal deliveryFee = BigDecimal.ZERO;
	    BigDecimal platformFee = BigDecimal.ZERO;

	    // Delivery rule
	    if (itemTotal.compareTo(BigDecimal.valueOf(100)) < 0) {
	        deliveryFee = BigDecimal.valueOf(40);
	        platformFee = BigDecimal.valueOf(6);
	    }

	    // GST on itemTotal + deliveryFee
	    BigDecimal taxableAmount = itemTotal.add(deliveryFee);

	    BigDecimal cgst = taxableAmount.multiply(BigDecimal.valueOf(0.09));
	    BigDecimal sgst = taxableAmount.multiply(BigDecimal.valueOf(0.09));

	    BigDecimal toPay = itemTotal
	            .add(deliveryFee)
	            .add(platformFee)
	            .add(cgst)
	            .add(sgst);

	    bill.setItemTotal(itemTotal.setScale(2, RoundingMode.HALF_UP).doubleValue());
	    bill.setDeliveryFee(deliveryFee.setScale(2, RoundingMode.HALF_UP).doubleValue());
	    bill.setPlatformFee(platformFee.setScale(2, RoundingMode.HALF_UP).doubleValue());
	    bill.setCgst(cgst.setScale(2, RoundingMode.HALF_UP).doubleValue());
	    bill.setSgst(sgst.setScale(2, RoundingMode.HALF_UP).doubleValue());
	    bill.setToPay(toPay.setScale(2, RoundingMode.HALF_UP).doubleValue());

	    return bill;
	}

    public List<Restaurant> getFirstFiveRestaurants() {

        List<Restaurant> all = new ArrayList<>();
        restRepo.findAll().forEach(all::add);

        return all.stream().limit(8).toList();
    }

    public List<Restaurant> getNextRestaurants(int offset, int limit) {

        List<Restaurant> all = new ArrayList<>();
        restRepo.findAll().forEach(all::add);

        return all.stream()
                .skip(offset)
                .limit(limit)
                .toList();
    }


	
	
}

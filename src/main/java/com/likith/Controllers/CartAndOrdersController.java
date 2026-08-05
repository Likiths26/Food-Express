package com.likith.Controllers;

import com.likith.Entity.Users;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.likith.Entity.Bill;
import com.likith.Entity.Menu;
import com.likith.Services.RestaurentSevices;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.servlet.http.HttpSession;

@Controller
public class CartAndOrdersController {

	
	@Autowired
	RestaurentSevices restService;

	@PostMapping("viewcart")
	public String handleCart(
			@RequestParam int itemId,
			@RequestParam int restaurantId,
			@RequestParam String action,
			HttpSession session) {

		Map<Integer, Integer> cart =
				(Map<Integer, Integer>) session.getAttribute("cart");

		Integer sessionRestaurantId =
				(Integer) session.getAttribute("restaurantId");

		if (cart == null) {
			cart = new HashMap<>();
		}

		// 🔥 Check restaurant rule
		if (sessionRestaurantId != null && sessionRestaurantId != restaurantId) {
			// Different restaurant → clear old cart
			cart.clear();
		}

		// Update restaurantId in session
		session.setAttribute("restaurantId", restaurantId);

		int currentQty = cart.getOrDefault(itemId, 0);

		if (action.equals("add") || action.equals("increase")) {
			cart.put(itemId, currentQty + 1);
		}

		if (action.equals("decrease")) {
			if (currentQty > 1) {
				cart.put(itemId, currentQty - 1);
			} else {
				cart.remove(itemId);
			}
		}

		session.setAttribute("cart", cart);

		return "redirect:/cart";
	}
	
	@GetMapping("/cart")
	public String showCart(Model model, HttpSession session) {

	    Map<Integer, Integer> cart =(Map<Integer, Integer>) session.getAttribute("cart");

	    if (cart == null) {
	        cart = new HashMap<>();
	    }

		Object user = session.getAttribute("loggedInUser");

		if (user != null) {
			model.addAttribute("isLoggedIn", true);
			model.addAttribute("userName", ((Users) user).getName());
		} else {
			model.addAttribute("isLoggedIn", false);
		}

	    Map<Menu, Integer> cartItems = new LinkedHashMap<>();

	    double itemTotal = 0;

	    for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

	        int itemId = entry.getKey();
	        int quantity = entry.getValue();

	        Menu item = restService.getItemById(itemId);

	        cartItems.put(item, quantity);

	        itemTotal += item.getPrice() * quantity;
	    }

	    Bill bill = restService.calculateBill(itemTotal);

	    session.setAttribute("cartItems", cartItems);
	    session.setAttribute("bill", bill);
	    return "cart";
	}

	

}

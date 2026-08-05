package com.likith.Controllers;

import java.util.List;

import com.likith.Entity.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.likith.Entity.Menu;
import com.likith.Entity.Restaurant;
import com.likith.Entity.Users;
import com.likith.Services.RestaurentSevices;

import jakarta.servlet.http.HttpSession;

@Controller
public class RestaurentController {

	@Autowired
	RestaurentSevices restService;
	
	
	
	@GetMapping("/restaurants")
	public String getRestaurents(Model model, HttpSession session) {
		List<Restaurant> restourents = restService.getAll();
		
		 // Login check
        Object user = session.getAttribute("loggedInUser");

        if (user != null) {
            model.addAttribute("isLoggedIn", true);
            model.addAttribute("userName", ((Users) user).getName());
        } else {
            model.addAttribute("isLoggedIn", false);
        }
		model.addAttribute("restaurants",restourents);
		System.out.println(restourents);
		return "restaurents";
	}
	
	
	
	@GetMapping("/menu/{restoId}")
	public String getMenu(@PathVariable("restoId") int restId,Model model,
			HttpSession session) {
		
		System.out.println("menu");
		 // Login check
        Object user = session.getAttribute("loggedInUser");

        if (user != null) {
            model.addAttribute("isLoggedIn", true);
            model.addAttribute("userName", ((Users) user).getName());
        } else {
            model.addAttribute("isLoggedIn", false);
        }
		List<Menu> menu = restService.getMenuById(restId);
		Restaurant restaurant = restService.getById(restId);
		model.addAttribute("menuList", menu);
		model.addAttribute("restaurant", restaurant);
		return "menu";
	}
	
	
}

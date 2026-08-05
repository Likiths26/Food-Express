package com.likith.Controllers;

import java.util.List;

import com.likith.Entity.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.likith.Entity.Address;
import com.likith.Entity.Restaurant;
import com.likith.Entity.Users;
import com.likith.Services.RestaurentSevices;
import com.likith.Services.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class UserController {


	@Autowired
	UserService userService;

	@Autowired
	RestaurentSevices restService;
	
	@GetMapping("user")
	public List<Users> getAll() {
		return userService.getAllUser();
	}
	
	
	@GetMapping("/")
	public String landingPage() {
		return "landing";
	}
	

	    @GetMapping("home")
	    public String homePage(Model model, HttpSession session) {

	        // Login check
	        Object user = session.getAttribute("loggedInUser");

	        if (user != null) {
	            model.addAttribute("isLoggedIn", true);
	            model.addAttribute("userName", ((Users) user).getName());
	        } else {
	            model.addAttribute("isLoggedIn", false);
	        }

	        // First 5 restaurants
	        List<Restaurant> restaurants = restService.getFirstFiveRestaurants();
	        model.addAttribute("restaurants", restaurants);

	        return "home";
	    }

	    @GetMapping("/restaurants/load-more")
	    @ResponseBody
	    public List<Restaurant> loadMoreRestaurants(@RequestParam int offset) {
	        return restService.getNextRestaurants(offset, 10);
	    }


	
	
	@PostMapping("login")
	public String CheckLogin(@RequestParam("user") String email,
			@RequestParam String password,  
			HttpSession session,Model model) {
			boolean b=userService.chceckLogin(email,password);
			System.out.println(b);
			String commingFrom=(String)session.getAttribute("commingFrom");
			
			
			if(b) {
				session.setAttribute("Logedemail", email);
				Users user=userService.getUser(email);
				session.setAttribute("loggedInUser", user);
				if(commingFrom!=null) {
					return "redirect:/checkinfo";
				}
				return "redirect:/home";
			}else {
				model.addAttribute("error", "Invalid Email or Password");
				return "login";
			}
	}
	
	@GetMapping("userlogin")
	public String Login() {
		return "login";
	}
	
	
	@GetMapping("addrescall")
	public String getAddress() {
		return "address";
	}
	
	
	@PostMapping("addressinfo")
	public String settingAddress(@RequestParam String name,@RequestParam String phoneNumber,
			@RequestParam String building,@RequestParam String address,@RequestParam String city,
			@RequestParam String pincode,@RequestParam String landmark,
			HttpSession session,Model model ) {
		
		
		String user=(String) session.getAttribute("Logedemail");
		
		Address addres = userService.putAddress(user, name,phoneNumber,building,
				address, city,pincode,landmark);
		
		String commingFrom=(String)session.getAttribute("commingFrom");
		if(commingFrom!=null && commingFrom.equals("cart")) {
			System.out.println("going outside from addressinfo");
			return "redirect:/checkinfo";			
		}
		else {
			return "redirect:/restaurants";
		}
	}
	
	
	
	@GetMapping("signup")
	public String signUp() {
		return "/signup";
	}
	
	@PostMapping("signup")
	public String newUser(@ModelAttribute Users user,Model model,HttpSession session) {
		
		String email=user.getEmail();
		System.out.println(user.getPhoneNo());
		Boolean b=userService.isRegister(email);
		if(b) {
			model.addAttribute("error", "This email is registered ");
			return "login";
		}
		
		String userEmial = userService.setNewUser(user);

		session.setAttribute("Logedemail", userEmial);

		session.setAttribute("Logedemail", email);
		Users users=userService.getUser(email);
		session.setAttribute("loggedInUser", users);

		return "redirect:/addrescall";
	}
	
	
	@GetMapping("forgetpassword")
	public String proget() {
		return "forget";
	}
	
	
	@PostMapping("forgetpassword")
	public String forgetPassword(@RequestParam String email,
			@RequestParam String password, Model model) {
		
		 boolean updated = userService.updatePassword(email, password);

		    if (updated) {
		        model.addAttribute("error", "Password updated successfully");
		        return "login";
		    } else {
		        model.addAttribute("error", "Email not found");
		        return "forget";
		    }
	}

//	@GetMapping("/test")
//	public String test() {
//		String s = null;
//		s.length();   // Throws NullPointerException
//		return "home";
//	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/home";
	}
}

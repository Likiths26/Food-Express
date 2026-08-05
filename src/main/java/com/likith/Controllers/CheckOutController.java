package com.likith.Controllers;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.likith.Entity.Address;
import com.likith.Entity.Bill;
import com.likith.Entity.Menu;
import com.likith.Entity.Order;
import com.likith.Entity.OrderItem;
import com.likith.Reops.OrderItemRepo;
import com.likith.Reops.OrderRepo;
import com.likith.Services.OrderService;
import com.likith.Services.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CheckOutController {
	
	@Autowired
	UserService userService;

	@Autowired
	OrderService orderService;
	
	@GetMapping("/checkinfo")
	public String checkOutInfo(Model model, HttpSession session) {
		System.out.println("inside checkouinfo controller");
		String user=(String)session.getAttribute("Logedemail");
		String comming="cart";
		
		if(user==null) {
			session.setAttribute("commingFrom", comming);
			return "redirect:/userlogin";
		}
		List<Address> addressList = userService.getAddress(user);
		if(addressList==null || addressList.isEmpty()) {
			session.setAttribute("commingFrom", comming);
			return "redirect:/addrescall";
		}
		session.setAttribute("addressList", addressList);
		return "checkout.html";
	}
	
	

	@PostMapping("/confirm")
	public String placeOrder(
	        @RequestParam("addressId") int addressId,
	        @RequestParam("payment") String paymentMethod,
	        HttpSession session) {

	    Map<Menu, Integer> cartItems =
	            (Map<Menu, Integer>) session.getAttribute("cartItems");

	    Bill bill = (Bill) session.getAttribute("bill");

	    String email = (String) session.getAttribute("Logedemail");
	    Integer restaurantId = (Integer) session.getAttribute("restaurantId");
	    
	    System.out.println(email+" "+restaurantId);
	    if (email == null) {
	        return "redirect:/userlogin";
	    }

	    if (cartItems == null || cartItems.isEmpty()) {
	        return "redirect:/cart";
	    }

	    // 1️⃣ Create Order
	    Order order = new Order();
	    order.setUserEmail(email);
	    order.setRestaurantId(restaurantId);
	    order.setOrderDate(new java.sql.Timestamp(System.currentTimeMillis()));
	    order.setTotalAmount(bill.getToPay());
	    order.setAddress(addressId);
	    order.setPaymentMethod(paymentMethod);
	    order.setStatus("Pending");

	    Order savedOrder = orderService.saveToOrder(order);

	    // 2️⃣ Save Order Items
	    for (Map.Entry<Menu, Integer> entry : cartItems.entrySet()) {

	        Menu menu = entry.getKey();
	        int quantity = entry.getValue();

	        OrderItem orderItem = new OrderItem();
	        orderItem.setOrderId(savedOrder.getOrderId());
	        orderItem.setMenuItem(menu);
	        orderItem.setQuantity(quantity);
	        orderItem.setItemTotal(menu.getPrice() * quantity);

	        orderService.saveToItems(orderItem);
	    }

	    // 3️⃣ Clear Session
	    session.removeAttribute("cart");
	    session.removeAttribute("cartItems");
	    session.removeAttribute("restaurantId");
	    session.removeAttribute("bill");
		session.removeAttribute("commingFrom");

	    return "confirmation";
	}
}

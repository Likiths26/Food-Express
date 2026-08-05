package com.likith.Services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.likith.Entity.Users;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.likith.Entity.Address;
import com.likith.Entity.Users;
import com.likith.Reops.AddressRepo;
import com.likith.Reops.UserRepo;

@Service
public class UserService {

	@Autowired
	UserRepo userRepo;
	
	@Autowired
	AddressRepo addressRepo;
	
	public List<Users> getAllUser() {
		 List<Users> allUsers=(List<Users>)userRepo.findAll();
		 
		 return allUsers;
	}

	public Users getByEmail(String userId) {
		Users byEmail = userRepo.findByEmail(userId);
		
		return byEmail;
	}
	public boolean chceckLogin(String email,String password) {
		
		Users user=getByEmail(email);
		if(user!=null) {
			if(user.getEmail().equals(email)&& user.getPassword().equals(password)) {
			return true;
			}
		}
		
		
		return false;
	}


	public List<Address> getAddress(String user) {
		
		List<Address> addressList = addressRepo.findByemail(user);
		
		return addressList;
	}

//	public Address putAddress(String email, String name, String phoneNumber, String city, String pincode,
//			String building,String landmark) {
//		System.out.println("inside putAddress");
//		Address address=new Address( );
//		Address addres = addressRepo.save(address);
//		
//		return addres;
//	}

	public Address putAddress(String user, String name, String phoneNumber, String building, String address,
			String city, String pincode, String landmark) {
		System.out.println("inside putAddress");
		Address adress=new Address(user,name,phoneNumber,building,address,city,pincode,landmark );
		Address addres = addressRepo.save(adress);
		return addres;
	}

	public Boolean isRegister(String email) {
		
		Users byEmail = userRepo.findByEmail(email);
		if(byEmail==null) {
			return false;
		}else {
			return true;
		}
		
	}

	public String setNewUser(Users user) {
		
		Users save = userRepo.save(user);

		return user.getEmail();
		
	}

	public boolean updatePassword(String email, String password) {
	        Users user = userRepo.findByEmail(email);

	        if (user != null) {
	            user.setPassword(password);
	            userRepo.save(user);
	            return true;
	        }

	        return false;
	}

	public Users getUser(String email) {
		
		Users user = userRepo.findByEmail(email);
		
		return user;
	}



}

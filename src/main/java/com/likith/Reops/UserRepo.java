package com.likith.Reops;

import com.likith.Entity.Users;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

import com.likith.Entity.Users;

@Component
public interface UserRepo extends CrudRepository<Users, String>{
	
	Users findByEmail(String email);
}

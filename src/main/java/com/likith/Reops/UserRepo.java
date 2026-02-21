package com.likith.Reops;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;

import com.likith.Entity.User;

@Component
public interface UserRepo extends CrudRepository<User, String>{
	
	User findByEmail(String email);
}

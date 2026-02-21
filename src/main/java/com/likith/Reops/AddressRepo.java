package com.likith.Reops;

import java.util.List;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import com.likith.Entity.Address;

@Service
public interface AddressRepo extends CrudRepository<Address, Integer>{
	List<Address> findByemail(String email);
}

package com.demo.Service;

import java.util.List;

import com.demo.model.AppUser;

public interface UserService {
	
	void saveUser(AppUser user);
	 AppUser findByUsername(String username); 
	 List<AppUser> findAllUsers();
}

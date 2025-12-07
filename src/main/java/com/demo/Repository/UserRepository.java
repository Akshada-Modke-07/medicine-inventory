package com.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.model.AppUser;

public interface UserRepository extends JpaRepository<AppUser, Integer>{
	AppUser findByUsername(String username);

}

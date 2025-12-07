package com.demo.Service;

import com.demo.Repository.UserRepository;
import com.demo.model.AppUser;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void saveUser(AppUser user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));  // 🔥 encode!
        repo.save(user);
    }

    @Override
    public AppUser findByUsername(String username) {
        return repo.findByUsername(username);
    }
    
    @Override
    public List<AppUser> findAllUsers() {
        return repo.findAll();
    }
}

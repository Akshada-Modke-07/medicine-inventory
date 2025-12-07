package com.demo.security;

import com.demo.Repository.AdminRepository;
import com.demo.Repository.UserRepository;
import com.demo.model.Admin;
import com.demo.model.AppUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private AdminRepository adminRepo;

    @Autowired
    private UserRepository userRepo;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // 1) First check in ADMIN table
        Admin admin = adminRepo.findByUsername(username);
        if (admin != null) {
            return User.builder()
                    .username(admin.getUsername())
                    .password(admin.getPassword())
                    .roles("ADMIN")   // forces ADMIN role
                    .build();
        }

        // 2) Then check in USER table
        AppUser user = userRepo.findByUsername(username);
        if (user != null) {
            return User.builder()
                    .username(user.getUsername())
                    .password(user.getPassword())
                    .roles(user.getRole()) // USER role
                    .build();
        }

        throw new UsernameNotFoundException("User not found!");
    }
}

package com.avisoft.e_commerce_api.security;

import com.avisoft.e_commerce_api.entity.User; // Import your entity class
import com.avisoft.e_commerce_api.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    // Load user by email (used as username)
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "User not found with email: " + email));

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getEmail())
                .password(user.getPassword())
                // If DB stores without "ROLE_" prefix
                .roles(user.getRole())
                // If DB stores with "ROLE_" prefix, use:
                // .authorities(user.getRole())
                .build();
    }
}

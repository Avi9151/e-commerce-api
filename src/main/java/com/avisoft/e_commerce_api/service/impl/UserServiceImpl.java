package com.avisoft.e_commerce_api.service.impl;

import com.avisoft.e_commerce_api.dto.UserDTO;
import com.avisoft.e_commerce_api.entity.User;
import com.avisoft.e_commerce_api.exception.ResourceNotFoundException;
import com.avisoft.e_commerce_api.repository.UserRepository;
import com.avisoft.e_commerce_api.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public Optional<UserDTO> login(String email, String password) {
        return userRepository.findByEmail(email)
                .filter(user -> user.getPassword().equals(password))
                .map(user -> new UserDTO(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole()
                ));
    }

    @Override
    public List<UserDTO> getAllUser() {
        return userRepository.findAll()
                .stream()
//                .filter(user -> !"ADMIN".equalsIgnoreCase(user.getRole()))
                .map(user -> new UserDTO(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole()
                ))
                .toList();
    }

    @Override
    public UserDTO getUserById(Long id) {
        return userRepository.findById(id)
                .map(user -> new UserDTO(
                        user.getId(),
                        user.getName(),
                        user.getEmail(),
                        user.getRole()
                ))
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: "+id));
    }


}

package com.avisoft.e_commerce_api.service;

import com.avisoft.e_commerce_api.dto.UserDTO;
import com.avisoft.e_commerce_api.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {

    public User registerUser(User user);

    public Optional<UserDTO> login(String email, String password);

    public List<UserDTO> getAllUser();

    public UserDTO getUserById(Long id);
}

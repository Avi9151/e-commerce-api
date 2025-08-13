package com.avisoft.e_commerce_api.controller;

import com.avisoft.e_commerce_api.dto.UserDTO;
import com.avisoft.e_commerce_api.entity.User;
import com.avisoft.e_commerce_api.security.JwtUtil;
import com.avisoft.e_commerce_api.service.impl.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserServiceImpl userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<UserDTO> register(@Valid @RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userService.registerUser(user);

        UserDTO userDTO = new UserDTO();
        userDTO.setId(savedUser.getId());
        userDTO.setName(savedUser.getName());
        userDTO.setEmail(savedUser.getEmail());
        userDTO.setRole(savedUser.getRole());

        return new ResponseEntity<>(userDTO, HttpStatus.CREATED);
    }

//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials){
//        Optional<UserDTO> user = userService.login(
//                credentials.get("email"),
//                credentials.get("password"));
//        return user.isPresent()
//                ? ResponseEntity.ok(user.get())
//                : ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                .body("Invalid credentials");
//    }

//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials){
//        String email = credentials.get("email");
//        String password = credentials.get("password");
//
//        Optional<UserDTO> user = userService.login(email, password);
//
//        if (user.isPresent()){
//            //Generate JWT token for the authenticated user
//            String token = jwtUtil.generateToken(email);
//
//            //Build response
//            Map<String, Object> response = new HashMap<>();
//            response.put("user", user.get());
//            response.put("token", token);
//
//            return ResponseEntity.ok(response);
//        }
//
//        //If login fails
//        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
//                .body(Collections.singletonMap("error", "Invalid email or password"));
//    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {

        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(credentials.get("email"), credentials.get("password"))
            );

            String token = jwtUtil.generateToken(auth.getName());

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("username", auth.getName());

            return ResponseEntity.ok(response);
        } catch (BadCredentialsException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Collections.singletonMap("error", "Invalid email or password"));
        }

    }

    @GetMapping
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUser());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }
}

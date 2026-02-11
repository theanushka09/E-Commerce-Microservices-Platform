package com.app.ecom.controller;

import com.app.ecom.dto.userRequest;  //userRequest DTO
import com.app.ecom.dto.userResponse;  //userResponse DTO
import com.app.ecom.service.UserService;  // to call UserService methods
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity; //class represents the entire HTTP response, allows to control the status code, headers, and body
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<List<userResponse>> getAllUsers() {
        return ResponseEntity.ok(userService.fetchAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<userResponse> getUser(@PathVariable Long id) {
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody userRequest userRequest) {
        userService.addUser(userRequest);
        return ResponseEntity.ok("user added");
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Long id,
                                             @RequestBody userRequest updateUserRequest) {
        boolean updated = userService.updateUser(id, updateUserRequest);
        if(updated) {
            return ResponseEntity.ok("user updated");
        }
        return ResponseEntity.notFound().build();
    }
}

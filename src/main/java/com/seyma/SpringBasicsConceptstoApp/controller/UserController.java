package com.seyma.SpringBasicsConceptstoApp.controller;

import com.seyma.SpringBasicsConceptstoApp.dto.request.UserRequest;
import com.seyma.SpringBasicsConceptstoApp.dto.response.UserResponse;
import com.seyma.SpringBasicsConceptstoApp.model.User;
import com.seyma.SpringBasicsConceptstoApp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/addUser")
    public UserResponse addUser(@RequestBody UserRequest userRequest)
    {
        return userService.addUser(userRequest);
    }

    @GetMapping("/users")
    public Page<UserResponse> getAllUsers( @RequestParam(defaultValue = "0") int page,
                                           @RequestParam(defaultValue = "10") int size) {
        return userService.getAllUsers(page,size);
    }
}
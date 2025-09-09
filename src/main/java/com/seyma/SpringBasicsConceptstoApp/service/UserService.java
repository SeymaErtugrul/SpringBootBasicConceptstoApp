package com.seyma.SpringBasicsConceptstoApp.service;

import com.seyma.SpringBasicsConceptstoApp.dto.request.UserRequest;
import com.seyma.SpringBasicsConceptstoApp.dto.response.UserResponse;
import com.seyma.SpringBasicsConceptstoApp.model.User;
import org.springframework.data.domain.Page;

public interface UserService {
    UserResponse addUser(UserRequest userRequest);
    void deleteUser(Long id);
    Page<UserResponse> getAllUsers(int page, int size);
    User updateUser(Long id, String name, String email, String password);
}

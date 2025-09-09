package com.seyma.SpringBasicsConceptstoApp.service.impl;

import com.seyma.SpringBasicsConceptstoApp.dto.request.UserRequest;
import com.seyma.SpringBasicsConceptstoApp.dto.response.UserResponse;
import com.seyma.SpringBasicsConceptstoApp.model.User;
import com.seyma.SpringBasicsConceptstoApp.repository.UserRepository;
import com.seyma.SpringBasicsConceptstoApp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public UserResponse addUser(UserRequest userRequest) {
        User user = modelMapper.map(userRequest, User.class);
        user = userRepository.save(user);
        return modelMapper.map(user, UserResponse.class);
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED,rollbackFor = Exception.class)
    public void deleteUser(Long id) {
        User user= userRepository.findById(id) .orElseThrow(() -> new RuntimeException("Böyle bir kullanıcı yok"));
        userRepository.delete(user);
    }

    @Override
    @Transactional(readOnly = true, isolation =Isolation.READ_COMMITTED)
    public Page<UserResponse> getAllUsers(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        return userRepository.findAll(pageable)
                .map(user -> new UserResponse(
                        user.getId(),
                        user.getUsername(),
                        user.getEmail()
                ));
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = Exception.class)
    public UserResponse updateUser(Long id, UserRequest userRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Böyle bir kullanıcı yok"));

        modelMapper.map(userRequest, user);
        user = userRepository.save(user);

        if (user.getEmail().contains("rollback")) {
            throw new RuntimeException("Rollback testi!");
        }

        return modelMapper.map(user, UserResponse.class);
    }

}

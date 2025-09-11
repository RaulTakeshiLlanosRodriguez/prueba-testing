package com.microservice.user_ms.service;

import com.microservice.user_ms.model.dto.UserUpdateRequestDto;
import com.microservice.user_ms.model.entity.User;

import java.util.List;

public interface UserService {

    public List<User> listAll();

    public User findById(Long id);

    public User save(User user);

    public User update(UserUpdateRequestDto user, Long id);
    public void delete(Long id);
    List<User> findByActive();
    User findByEmail(String email);
}

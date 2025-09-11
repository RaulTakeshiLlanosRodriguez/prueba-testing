package com.microservice.user_ms.repository;

import com.microservice.user_ms.model.entity.User;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface UserRepository extends CrudRepository<User, Long> {


    List<User> findByActiveTrue();
    User findByEmail(String email);

}

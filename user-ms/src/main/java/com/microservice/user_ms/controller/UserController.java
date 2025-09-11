package com.microservice.user_ms.controller;

import com.microservice.user_ms.model.dto.UserDto;
import com.microservice.user_ms.model.dto.UserSaveRequestDto;
import com.microservice.user_ms.model.dto.UserSaveResponseDto;
import com.microservice.user_ms.model.dto.UserUpdateRequestDto;
import com.microservice.user_ms.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.microservice.user_ms.mapper.UserMapper.INSTANCE;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<UserDto> getAllUsers() {
        return INSTANCE.map(userService.listAll());
    }

    @GetMapping("/{id}")
    public UserDto getUserById(@PathVariable Long id) {
        return INSTANCE.map(userService.findById(id));
    }

    @PostMapping
    public UserSaveResponseDto save(@Valid @RequestBody UserSaveRequestDto userSaveRequestDto) {
        return INSTANCE.toUserSaveResponseDto(userService.save(INSTANCE.toEntity(userSaveRequestDto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserSaveResponseDto> update(@Valid @RequestBody UserUpdateRequestDto userUpdateRequestDto, @PathVariable Long id){

        return ResponseEntity
                .ok(INSTANCE
                        .toUserSaveResponseDto(userService
                                .update(userUpdateRequestDto, id)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/find-by-active")
    public ResponseEntity<List<UserDto>> getUsersActive() {
        return ResponseEntity.ok(INSTANCE.map(userService.findByActive()));
    }

    @GetMapping("/find-by-email")
    public ResponseEntity<UserDto> getUserByEmail(@RequestParam String email) {
        return ResponseEntity.ok(INSTANCE.map(userService.findByEmail(email)));
    }
}

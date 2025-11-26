package com.example.demo.contoller;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/users")
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping
    public ResponseEntity<List<User>> getAllUser() {
        return ResponseEntity.ok(userService.getAllUser());
    }

    @GetMapping("{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id ) {
        return ResponseEntity.ok(userService.getUser(id));
    }

    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody @Valid UserDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(dto));
    }

    @PutMapping("{id}")
    public ResponseEntity<User> updateUser (@RequestBody @Valid  UserDto dto , @PathVariable Long id) {
        return ResponseEntity.ok(userService.updateUser(id , dto));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteUser ( @PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok("User deleted Successfully!");
    }

}

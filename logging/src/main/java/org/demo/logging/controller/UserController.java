package org.demo.logging.controller;

import lombok.RequiredArgsConstructor;
import org.demo.logging.entity.User;
import org.demo.logging.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private static final Logger log =
            LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) { this.userService = userService; }

    // CREATE USER
    @PostMapping
    public ResponseEntity<User> createUser(
            @RequestBody User request) {

        log.info("Received request to create user");

        User response = userService.createUser(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    // GET USER
    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(
            @PathVariable Long id) {

        log.info("Received request to fetch user. UserId: {}", id);

        return ResponseEntity.ok(
                userService.getUserById(id)
        );
    }

    public ResponseEntity<List<User>> getAllUsers() {

        log.info("Received request to fetch all users");

        return ResponseEntity.ok(
                userService.getAllUsers()
        );
    }

    // DELETE USER
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(
            @PathVariable Long id) {

        log.info("Received request to delete user. UserId: {}", id);

        userService.deleteUser(id);

        return ResponseEntity.noContent().build();
    }
}

package org.demo.logging.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.demo.logging.entity.User;
import org.demo.logging.exception.DuplicateEmailException;
import org.demo.logging.exception.UserNotFoundException;
import org.demo.logging.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // CREATE USER
    public User createUser(User user){
        log.info("Starting user creation");

        // Check duplicate email
        if (userRepository.existsByEmail(user.getEmail())) {
            log.warn("Duplicate email attempted: {}", user.getEmail());
            throw new DuplicateEmailException(
                    "Email already exists: " + user.getEmail()
            );
        }

        User savedUser = userRepository.save(user);
        log.info("User created successfully. UserId: {}", savedUser.getId());
        return savedUser;
    }

        // GET USER BY ID
        public User getUserById (Long id){

            log.debug("Fetching user. UserId: {}", id);

            User user = userRepository.findById(id)
                    .orElseThrow(() -> {
                        log.warn("User not found. UserId: {}", id);

                        return new UserNotFoundException(
                                "User not found with ID: " + id
                        );
                    });

            log.info("User fetched successfully. UserId: {}", id);

            return user;
        }

        // GET ALL USERS
        public List<User> getAllUsers () {

            log.debug("Fetching all users");

            List<User> users = userRepository
                    .findAll();

            log.info("Total users fetched: {}", users.size());

            return users;
        }

        // DELETE USER
        public void deleteUser (Long id){

            log.info("Starting user deletion. UserId: {}", id);

            User user = userRepository.findById(id)
                    .orElseThrow(() -> {
                        log.warn("Cannot delete. User not found. UserId: {}", id);

                        return new UserNotFoundException(
                                "User not found with ID: " + id
                        );
                    });

            userRepository.delete(user);

            log.info("User deleted successfully. UserId: {}", id);
        }
    }

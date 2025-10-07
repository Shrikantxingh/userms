package com.example.userms.api;

import com.example.userms.domain.User;
import com.example.userms.repo.UserRepository;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;


@RestController
@RequestMapping("/users")
public class UserResource {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserResource.class);

    @Autowired
    private UserRepository repo;

    @GetMapping
    public List<User> getAllUsers() {
        LOGGER.info("Getting all users from database");
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Integer id) {
        LOGGER.info("Getting user by Id from database", id);
        Optional<User> userFound = repo.findById(id);
        if(userFound.isEmpty()) { // 404 http status code
            LOGGER.error("User not found with  Id {}", id);
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(userFound.get()); // 200 http status code
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User newUser) {
        newUser.setId(null);
        LOGGER.info("Saving user in the database");
        User savedUser = repo.save(newUser);
        //201 http status code
        return ResponseEntity.created(URI.create(savedUser.getId().toString())).body(savedUser);
    }
}

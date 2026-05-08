package com.runninglaw.tokenisation.controller;

import java.util.UUID;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.runninglaw.tokenisation.model.UserRequest;
import com.runninglaw.tokenisation.model.UserResponse;

@RestController
@RequestMapping("/users")
public class UserController {

	@GetMapping("/{id}")
	public ResponseEntity<UserResponse> getUserById(@PathVariable("id") UUID id) {
		return ResponseEntity.ok(new UserResponse(id));
	}

	@PostMapping
	public ResponseEntity<UserRequest> createUser(@Valid @RequestBody UserRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(request);
	}

	@PutMapping("/{id}")
	public ResponseEntity<UserRequest> updateUser(@PathVariable("id") UUID id,
			@Valid @RequestBody UserRequest request) {
		return ResponseEntity.ok(request);
	}

}

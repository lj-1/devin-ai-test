package com.runninglaw.tokenisation.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

	@GetMapping("/{id}")
	public ResponseEntity<String> getUserById(@PathVariable("id") UUID id) {
		return ResponseEntity.ok("User ID: " + id);
	}

}

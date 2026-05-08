package com.runninglaw.tokenisation.controller;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class UserControllerTest {

	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		mockMvc = MockMvcBuilders.standaloneSetup(new UserController()).build();
	}

	@Test
	void getUserById_returnsOkWithUserId() throws Exception {
		UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");

		mockMvc.perform(get("/users/{id}", userId))
				.andExpect(status().isOk())
				.andExpect(content().string("User ID: " + userId));
	}

	@Test
	void getUserById_withRandomUuid_returnsOkWithUserId() throws Exception {
		UUID userId = UUID.randomUUID();

		mockMvc.perform(get("/users/{id}", userId))
				.andExpect(status().isOk())
				.andExpect(content().string("User ID: " + userId));
	}

	@Test
	void getUserById_withInvalidUuid_returnsBadRequest() throws Exception {
		mockMvc.perform(get("/users/{id}", "not-a-uuid"))
				.andExpect(status().isBadRequest());
	}

}

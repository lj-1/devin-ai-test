package com.runninglaw.tokenisation.controller;

import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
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

	@Test
	void createUser_returnsCreatedWithUserDetails() throws Exception {
		String requestBody = """
				{
					"firstName": "John",
					"lastName": "Doe",
					"age": 30,
					"phone": "07123456789",
					"houseNumber": "42",
					"addressLine1": "Baker Street",
					"addressLine2": "Marylebone",
					"postcode": "NW1 6XE"
				}
				""";

		mockMvc.perform(post("/users")
					.contentType(MediaType.APPLICATION_JSON)
					.content(requestBody))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.firstName").value("John"))
				.andExpect(jsonPath("$.lastName").value("Doe"))
				.andExpect(jsonPath("$.age").value(30))
				.andExpect(jsonPath("$.phone").value("07123456789"))
				.andExpect(jsonPath("$.houseNumber").value("42"))
				.andExpect(jsonPath("$.addressLine1").value("Baker Street"))
				.andExpect(jsonPath("$.addressLine2").value("Marylebone"))
				.andExpect(jsonPath("$.postcode").value("NW1 6XE"));
	}

	@Test
	void createUser_withEmptyBody_returnsBadRequest() throws Exception {
		mockMvc.perform(post("/users")
					.contentType(MediaType.APPLICATION_JSON)
					.content("{}"))
				.andExpect(status().isBadRequest());
	}

	@Test
	void createUser_withNoBody_returnsBadRequest() throws Exception {
		mockMvc.perform(post("/users")
					.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isBadRequest());
	}

	@Test
	void updateUser_returnsOkWithUpdatedDetails() throws Exception {
		UUID userId = UUID.fromString("550e8400-e29b-41d4-a716-446655440000");
		String requestBody = """
				{
					"firstName": "Jane",
					"lastName": "Smith",
					"age": 25,
					"phone": "07987654321",
					"houseNumber": "10",
					"addressLine1": "Oxford Street",
					"addressLine2": "Westminster",
					"postcode": "W1D 1BS"
				}
				""";

		mockMvc.perform(put("/users/{id}", userId)
					.contentType(MediaType.APPLICATION_JSON)
					.content(requestBody))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.firstName").value("Jane"))
				.andExpect(jsonPath("$.lastName").value("Smith"))
				.andExpect(jsonPath("$.age").value(25))
				.andExpect(jsonPath("$.phone").value("07987654321"))
				.andExpect(jsonPath("$.houseNumber").value("10"))
				.andExpect(jsonPath("$.addressLine1").value("Oxford Street"))
				.andExpect(jsonPath("$.addressLine2").value("Westminster"))
				.andExpect(jsonPath("$.postcode").value("W1D 1BS"));
	}

	@Test
	void updateUser_withInvalidUuid_returnsBadRequest() throws Exception {
		String requestBody = """
				{
					"firstName": "Jane",
					"lastName": "Smith",
					"age": 25,
					"phone": "07987654321",
					"houseNumber": "10",
					"addressLine1": "Oxford Street",
					"addressLine2": "Westminster",
					"postcode": "W1D 1BS"
				}
				""";

		mockMvc.perform(put("/users/{id}", "not-a-uuid")
					.contentType(MediaType.APPLICATION_JSON)
					.content(requestBody))
				.andExpect(status().isBadRequest());
	}

	@Test
	void updateUser_withNoBody_returnsBadRequest() throws Exception {
		UUID userId = UUID.randomUUID();

		mockMvc.perform(put("/users/{id}", userId)
					.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isBadRequest());
	}

}

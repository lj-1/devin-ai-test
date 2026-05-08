package com.runninglaw.tokenisation.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record UserRequest(
		@NotNull @NotBlank @Pattern(regexp = "^[a-zA-Z]+$", message = "must not contain special characters")
		String firstName,

		@NotNull @NotBlank @Pattern(regexp = "^[a-zA-Z]+$", message = "must not contain special characters")
		String lastName,

		@Min(value = 17, message = "must be greater than 16")
		int age,

		@NotNull @Pattern(regexp = "^\\+?\\d+$", message = "must contain only digits with optional country code prefix")
		String phone,

		String houseNumber,

		@NotNull
		String addressLine1,

		String addressLine2,

		@NotNull
		String postcode) {

}

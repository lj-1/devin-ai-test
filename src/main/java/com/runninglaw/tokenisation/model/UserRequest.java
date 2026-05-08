package com.runninglaw.tokenisation.model;

public record UserRequest(
		String firstName,
		String lastName,
		int age,
		String phone,
		String houseNumber,
		String addressLine1,
		String addressLine2,
		String postcode) {

}

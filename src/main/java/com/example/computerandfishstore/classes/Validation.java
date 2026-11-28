package com.example.computerandfishstore.classes;

/**
 * Helper class for ensuring a check passed, otherwise contains the reasoning for failure.
 * @param valid Whether validation was successful.
 * @param message The reasoning for failure.
 */
public record Validation(boolean valid, String message) {

	public Validation(boolean valid) {
		this(valid, "");
	}

	@Override
	public String toString() {
		return String.format(
			"%-20s%b%n%-20s%s",
			"Valid: ", valid,
			"Message: ", message
		);
	}

}

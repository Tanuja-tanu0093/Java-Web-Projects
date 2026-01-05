package org.admin_service;

public class AdminService {
//email id validation
	public static String validationOfAdminEmailId(String adminEmailId) {
		if ((adminEmailId != null)) {

			adminEmailId = adminEmailId.trim();

			if ((adminEmailId.contains("@gmail.com") || adminEmailId.contains("@yahoo.com")
					|| adminEmailId.contains("@outlook.com"))) {
				return adminEmailId;
			}
		}
		return null;

	}

	// Name validation

	public static boolean validationOfAdminName(String adminName) {
		if (adminName == null) {
			return false;
		}
		boolean nameIsValid = true;
		adminName = adminName.trim();
		for (int i = 0; i <adminName.length(); i++) {
			char ch = adminName.charAt(i);
			if (!Character.isAlphabetic(ch)) {
				nameIsValid = false;
				break;
			}

		}
		return nameIsValid;
	}

	// Password Validation

	public static boolean validatingAdminPassword(String adminPassword) {
		if (adminPassword == null || adminPassword.length() < 8) {
			return false;
		}
		adminPassword = adminPassword.trim();
		if (!Character.isUpperCase(adminPassword.charAt(0))) {
			return false;
		}

		int alphabetCount = 0;
		int digitCount = 0;
		int specialCharacterCount = 0;

		for (int i = 1; i < adminPassword.length(); i++) {
			char ch = adminPassword.charAt(i);
			if (Character.isAlphabetic(ch)) {
				alphabetCount++;
			} else if (Character.isDigit(ch)) {
				digitCount++;

			} else if (ch == ' ') {
				continue;
			} else {
				specialCharacterCount++;
			}

		}

		return (alphabetCount >= 5 && alphabetCount <= 10) && (digitCount >= 2 && digitCount <= 3)
				&& (specialCharacterCount >= 1 && specialCharacterCount <= 3);

	}

	// Number check

	public static boolean validationOfAdminNumber(String adminNumber) {

		if (adminNumber == null) {
			return false;

		}

		adminNumber = adminNumber.trim();
		if (adminNumber.length() != 10) {
			return false;
		}

		for (int i = 0; i <adminNumber.length() ; i++) {
			char ch = adminNumber.charAt(i);
			if (!Character.isDigit(ch)) {
				return false;
			}
		}
		return true;
	}
}

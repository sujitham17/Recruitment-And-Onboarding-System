package com.kce.recruitment.util;


import com.kce.recruitment.exception.ValidationException;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;


public class InputUtil {
public static void validateEmail(String email) throws ValidationException {
if (email == null || !email.contains("@")) {
throw new ValidationException("Invalid email format");
}
}


public static LocalDateTime parseDateTime(String input, String fieldName) throws ValidationException {
try {
return LocalDateTime.parse(input, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
} catch (DateTimeParseException e) {
throw new ValidationException("Invalid format for " + fieldName);
}
}
}
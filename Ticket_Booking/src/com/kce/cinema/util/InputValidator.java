package com.kce.cinema.util;

public class InputValidator {
    public static boolean isValidName(String name) {
        return name != null && name.matches("[A-Za-z ]+");
    }

    public static boolean isValidSeatNumber(int number, int capacity) {
        return number > 0 && number <= capacity;
    }
}

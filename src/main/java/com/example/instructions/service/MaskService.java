package com.example.instructions.service;

import org.springframework.stereotype.Service;

import java.util.Scanner;

@Service
public class MaskService {


    public String maskExceptLastFour(String input) {
        // Handle null or empty input
        if (input == null || input.isEmpty()) {
            return "";
        }

        int length = input.length();

        // If string length is less than or equal to 4, return as is
        if (length <= 4) {
            return input;
        }

        // Create mask for all but last 4 characters
        String mask = "*".repeat(length - 4);
        String lastFour = input.substring(length - 4);

        return mask + lastFour;
    }

    public String convertToRightTradeType(String input) {
        if (input == null || input.isEmpty()) {
            return null;
        }
        if ("BUY".equalsIgnoreCase(input)) {
            return "B";
        }else if ("SELL".equalsIgnoreCase(input)) {
            return "S";
        }
        return input;
    }

    public boolean isValidAlphanumeric(String input, int length) {
        if (input == null) return false; // Null check
        // ^ start, [A-Za-z0-9] allowed chars, {length} fixed size, $ end
        String regex = "^[A-Za-z0-9]{" + length + "}$";
        return input.matches(regex);
    }




}

package com.rastro.automation.utils;

import com.github.javafaker.Faker;
import lombok.extern.slf4j.Slf4j;

import java.util.Locale;
import java.util.Random;

/**
 * Random data generator for test data
 */
@Slf4j
public class RandomDataGenerator {

    private static final Faker faker = new Faker(new Locale("es"));
    private static final Random random = new Random();

    /**
     * Generate random username
     */
    public static String generateUsername() {
        return faker.name().username() + random.nextInt(10000);
    }

    /**
     * Generate random email
     */
    public static String generateEmail() {
        return generateUsername() + "@test.com";
    }

    /**
     * Generate random password
     */
    public static String generatePassword() {
        return faker.internet().password(8, 16, true, true, true);
    }

    /**
     * Generate strong password
     */
    public static String generateStrongPassword() {
        return "Test" + random.nextInt(1000) + "!" + faker.internet().password(6, 10);
    }

    /**
     * Generate random first name
     */
    public static String generateFirstName() {
        return faker.name().firstName();
    }

    /**
     * Generate random last name
     */
    public static String generateLastName() {
        return faker.name().lastName();
    }

    /**
     * Generate random number
     */
    public static int generateNumber(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    /**
     * Generate random alphanumeric string
     */
    public static String generateAlphanumeric(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < length; i++) {
            result.append(chars.charAt(random.nextInt(chars.length())));
        }
        return result.toString();
    }
}

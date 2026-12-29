package com.supply365.common.utilities;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

public class SystemUtility {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    // Look-alike characters (0/O, 1/l/I) are excluded because generated passwords are emailed to users.
    private static final String UPPERCASE = "ABCDEFGHJKLMNPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijkmnopqrstuvwxyz";
    private static final String DIGITS = "23456789";
    private static final String SPECIAL_CHARACTERS = "!@#$%^&*-_=+?";
    private static final String ALL_CHARACTERS = UPPERCASE + LOWERCASE + DIGITS + SPECIAL_CHARACTERS;

    private static final int DEFAULT_PASSWORD_LENGTH = 12;
    private static final int MIN_PASSWORD_LENGTH = 8;


    public static String generateId(String prefix) {
        String randomId = UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 4)
                .toUpperCase();

        return prefix.toUpperCase() + "-" + randomId;
    }

    /**
     * Generates a random password of {@value #DEFAULT_PASSWORD_LENGTH} characters.
     * @return random password
     */
    public static String generateRandomPassword() {
        return generateRandomPassword(DEFAULT_PASSWORD_LENGTH);
    }

    /**
     * Generates a cryptographically secure random password that always contains at least one
     * uppercase letter, one lowercase letter, one digit and one special character.
     * @param length password length, minimum {@value #MIN_PASSWORD_LENGTH}
     * @return random password
     */
    public static String generateRandomPassword(int length) {
        if (length < MIN_PASSWORD_LENGTH) {
            throw new IllegalArgumentException("Password length must be at least " + MIN_PASSWORD_LENGTH);
        }

        List<Character> characters = new ArrayList<>(length);
        characters.add(randomCharacterFrom(UPPERCASE));
        characters.add(randomCharacterFrom(LOWERCASE));
        characters.add(randomCharacterFrom(DIGITS));
        characters.add(randomCharacterFrom(SPECIAL_CHARACTERS));
        while (characters.size() < length) {
            characters.add(randomCharacterFrom(ALL_CHARACTERS));
        }
        // Shuffle so the guaranteed characters don't always sit in the first four positions.
        Collections.shuffle(characters, SECURE_RANDOM);

        StringBuilder password = new StringBuilder(length);
        for (char character : characters) {
            password.append(character);
        }
        return password.toString();
    }

    private static char randomCharacterFrom(String source) {
        return source.charAt(SECURE_RANDOM.nextInt(source.length()));
    }



}

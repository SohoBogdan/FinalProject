package utils;

import java.util.*;

public class RandomGenerator {
    public static int integerValue(int upperRange) {
        Random random = new Random();
        return random.nextInt(upperRange);
    }

    public static String stringValue(int count) {
        String CHARACTER_STRING = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder builder = new StringBuilder();
        while (count-- != 0) {
            int character = (int) (Math.random() * CHARACTER_STRING.length());
            builder.append(CHARACTER_STRING.charAt(character));
        }
        return builder.toString();
    }
    public static String numericStringValue(int count) {
        String NUMERIC_STRING = "0123456789";
        StringBuilder builder = new StringBuilder();
        while (count-- != 0) {
            int character = (int) (Math.random() * NUMERIC_STRING.length());
            builder.append(NUMERIC_STRING.charAt(character));
        }
        return builder.toString();
    }
}

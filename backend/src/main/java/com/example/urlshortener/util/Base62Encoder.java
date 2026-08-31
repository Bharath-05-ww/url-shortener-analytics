package com.example.urlshortener.util;


public final class Base62Encoder {

    private static final String ALPHABET =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final int BASE = ALPHABET.length(); // 62

    private Base62Encoder() {
        // utility class, not meant to be instantiated
    }

   
    public static String encode(long id) {
        if (id < 0) {
            throw new IllegalArgumentException("id must be non-negative, got: " + id);
        }
        if (id == 0) {
            return String.valueOf(ALPHABET.charAt(0));
        }

        StringBuilder sb = new StringBuilder();
        long remaining = id;
        while (remaining > 0) {
            int digit = (int) (remaining % BASE);
            sb.append(ALPHABET.charAt(digit));
            remaining /= BASE;
        }
        // digits were appended least-significant first, so reverse
        return sb.reverse().toString();
    }

   
    public static long decode(String code) {
        if (code == null || code.isEmpty()) {
            throw new IllegalArgumentException("code must not be null or empty");
        }

        long result = 0;
        for (int i = 0; i < code.length(); i++) {
            char c = code.charAt(i);
            int digit = ALPHABET.indexOf(c);
            if (digit < 0) {
                throw new IllegalArgumentException(
                        "invalid Base62 character '" + c + "' in code: " + code);
            }
            result = result * BASE + digit;
        }
        return result;
    }
}

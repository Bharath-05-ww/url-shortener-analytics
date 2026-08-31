package com.example.urlshortener.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class Base62EncoderTest {

    @Test
    void encode_zero_returnsFirstAlphabetChar() {
        assertEquals("0", Base62Encoder.encode(0));
    }

    @Test
    void encode_oneToSixtyOne_returnsSingleChar() {
        assertEquals("1", Base62Encoder.encode(1));
        assertEquals("9", Base62Encoder.encode(9));
        assertEquals("a", Base62Encoder.encode(10));
        assertEquals("z", Base62Encoder.encode(35));
        assertEquals("A", Base62Encoder.encode(36));
        assertEquals("Z", Base62Encoder.encode(61));
    }

    @Test
    void encode_sixtyTwo_rollsOverToTwoChars() {
        // 62 is the first value that needs a second digit: "10" in base62
        assertEquals("10", Base62Encoder.encode(62));
    }

    @Test
    void encode_largeId_producesSevenOrFewerChars() {
        // Sanity check on the "7 chars covers 3.5 trillion values" claim
        long nearMaxForSevenChars = 3_500_000_000_000L;
        String code = Base62Encoder.encode(nearMaxForSevenChars);
        assertEquals(true, code.length() <= 7,
                "expected 7 chars or fewer, got: " + code + " (" + code.length() + " chars)");
    }

    @ParameterizedTest
    @ValueSource(longs = {0L, 1L, 61L, 62L, 12345L, 999_999_999L, 3_521_614_606_207L, Long.MAX_VALUE})
    void encodeThenDecode_isRoundTrip(long id) {
        String code = Base62Encoder.encode(id);
        long decoded = Base62Encoder.decode(code);
        assertEquals(id, decoded, "round trip failed for id=" + id + " code=" + code);
    }

    @Test
    void decode_rejectsInvalidCharacters() {
        assertThrows(IllegalArgumentException.class, () -> Base62Encoder.decode("abc!"));
        assertThrows(IllegalArgumentException.class, () -> Base62Encoder.decode("has space"));
    }

    @Test
    void decode_rejectsNullOrEmpty() {
        assertThrows(IllegalArgumentException.class, () -> Base62Encoder.decode(""));
        assertThrows(IllegalArgumentException.class, () -> Base62Encoder.decode(null));
    }

    @Test
    void encode_rejectsNegativeIds() {
        assertThrows(IllegalArgumentException.class, () -> Base62Encoder.encode(-1));
    }
}

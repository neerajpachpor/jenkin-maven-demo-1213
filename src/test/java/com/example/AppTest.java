package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    @Test
    void greetsNamedUser() {
        assertEquals("Hello, Ada!", App.greeting("Ada"));
    }

    @Test
    void usesDefaultForBlankName() {
        assertEquals("Hello, world!", App.greeting("  "));
    }
}

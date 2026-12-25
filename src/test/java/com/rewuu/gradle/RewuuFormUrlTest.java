package com.rewuu.gradle;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class RewuuFormUrlTest {

    @Test
    void acceptsAValidRewuuFormUrl() {
        assertEquals("https://rewuu.com/f/product-demo", RewuuFormUrl.validate("https://rewuu.com/f/product-demo"));
        assertEquals("https://rewuu.com/f/abc_123", RewuuFormUrl.validate("  https://rewuu.com/f/abc_123/ "));
        assertEquals("product-demo", RewuuFormUrl.slugOf(RewuuFormUrl.validate("https://rewuu.com/f/product-demo")));
    }

    @Test
    void rejectsAnEmptyUrl() {
        IllegalArgumentException error = assertThrows(IllegalArgumentException.class, () -> RewuuFormUrl.validate(null));
        assertEquals(true, error.getMessage().contains("No Rewuu feedback form URL configured"));
    }

    @Test
    void rejectsNonHttpsAndOtherHosts() {
        assertThrows(IllegalArgumentException.class, () -> RewuuFormUrl.validate("http://rewuu.com/f/demo"));
        assertThrows(IllegalArgumentException.class, () -> RewuuFormUrl.validate("https://example.com/f/demo"));
        assertThrows(IllegalArgumentException.class, () -> RewuuFormUrl.validate("https://rewuu.com/other/demo"));
        assertThrows(IllegalArgumentException.class, () -> RewuuFormUrl.validate("https://rewuu.com/f/bad slug"));
    }
}

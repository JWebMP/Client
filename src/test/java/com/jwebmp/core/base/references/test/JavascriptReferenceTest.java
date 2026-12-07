package com.jwebmp.core.base.references.test;

import com.jwebmp.core.base.references.JavascriptReference;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JavascriptReferenceTest {

    @Test
    void enablesAndClearsDeferWithoutClearingAsync() {
        var reference = new JavascriptReference("fixture", 1.0, "scripts/fixture.js").setAsync(true);

        assertFalse(reference.isDefer());
        assertFalse(reference.getAdditionalOptions().contains("defer"));

        assertSame(reference, reference.setDefer(true));
        assertTrue(reference.isDefer());
        assertTrue(reference.getAdditionalOptions().contains("defer"));

        reference.setDefer(false);
        assertFalse(reference.isDefer());
        assertFalse(reference.getAdditionalOptions().contains("defer"));
        assertTrue(reference.getAdditionalOptions().contains("async"));
    }

    @Test
    void enablesAndClearsAsyncWithoutClearingDefer() {
        var reference = new JavascriptReference("fixture", 1.0, "scripts/fixture.js").setDefer(true);

        assertFalse(reference.isAsync());
        assertFalse(reference.getAdditionalOptions().contains("async"));

        assertSame(reference, reference.setAsync(true));
        assertTrue(reference.isAsync());
        assertTrue(reference.getAdditionalOptions().contains("async"));

        reference.setAsync(false);
        assertFalse(reference.isAsync());
        assertFalse(reference.getAdditionalOptions().contains("async"));
        assertTrue(reference.getAdditionalOptions().contains("defer"));
    }
}

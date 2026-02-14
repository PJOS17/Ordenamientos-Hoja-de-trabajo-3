package com.template;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {
    @Test
    @DisplayName("El metodo funciona de manera correcta")
    public void testMainRuns() {

        assertDoesNotThrow(() -> {

            Main main = new Main();
            assertNotNull(main);
        });
    }
}


package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class MainTest {

    @Test
    public void testAddition() {

        int a = 10;
        int b = 20;

        assertEquals(30, a + b);
    }
}

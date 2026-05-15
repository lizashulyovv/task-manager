package com.my.taskmanager;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void mainShouldRunWithoutCrashing() {
        assertDoesNotThrow(() -> {
            Main.main(new String[0]);
        });
    }
}
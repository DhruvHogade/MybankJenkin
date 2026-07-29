package com.fundwise;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class UntitledApplicationTests {

    @Test
    void demoTestCase() {
        String message = "Spring Boot";

        assertThat(message).contains("Boot");
    }
}

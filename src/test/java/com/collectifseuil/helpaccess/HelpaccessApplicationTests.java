package com.collectifseuil.helpaccess;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;

@Import(TestcontainersConfiguration.class)
@SpringBootTest
class HelpaccessApplicationTests {

    @Test
    void contextLoads() {
        // Starts the whole application on PostGIS: the Flyway migrations
        // and Hibernate schema validation (ddl-auto=validate) must succeed
    }
}

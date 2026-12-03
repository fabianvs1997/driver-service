package com.pase.driver_service;


import com.pase.driver_service.support.PostgresContainerConfig;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;

@Import(PostgresContainerConfig.class)
@SpringBootTest
@ActiveProfiles("test")
class DriverServiceApplicationTests {

	@Test
	void contextLoads() {
	}
}

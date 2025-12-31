package com.pnescior.springbootmanagementissue

import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT

@SpringBootTest(webEnvironment = RANDOM_PORT)
class SpringBootManagementIssueApplicationTests {
	@Test
	fun contextLoads() {
		assert(1 == 1)
	}
}

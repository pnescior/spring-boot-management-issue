package com.pnescior.springbootmanagementissue

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class TestEndpoint {
    @GetMapping("/test")
    fun helloWorld(): String {
        return "hello world"
    }
}

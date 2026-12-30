package com.manacars.health;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/test")
public class TestController {

    @GetMapping
    public String testGet() {
        System.out.println("Test GET API called");
        return "Mana Cars GET API is working!";
    }

    @PostMapping
    public String testPost(@RequestBody String request) {
        System.out.println("Test POST API called");
        System.out.println("Request received: " + request);

        return "Mana Cars POST API is working!";
    }
}
package com.circuit.circuitbreaker.controller;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@RestController
public class CircuitController {

    //private static final String CIRCUIT_NAME = "myService";
    private static final String CircuitName = "myService";

    @GetMapping("/greet")
    public String greetMsg(){

        return "All The Best For The Interview...";
    }
    @GetMapping("/data")
   // @CircuitBreaker(name = CIRCUIT_NAME, fallbackMethod = "getDataFromDb")
    @CircuitBreaker(name = CircuitName , fallbackMethod = "getDataFromDb")
    public String getDataFromRedis() {
        System.out.println("****** Trying to get data from Redis ********");

        boolean redisDown = new Random().nextInt(10) <= 8; // simulate 80% failure
        if (redisDown) {
            // Instead of throw -> return fallback directly
            return getDataFromDb(new RuntimeException("Redis Server is down"));
        }

        return "✅ Data accessed from Redis";
    }

    public String getDataFromDb(Throwable t) {
        System.out.println("********* Fallback: Getting data from Database *********");
        return "⚠️ Data accessed from the Database (fallback)";
    }

}

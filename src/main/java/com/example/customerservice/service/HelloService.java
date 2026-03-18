package com.example.customerservice.service;

import com.example.customerservice.dto.HelloResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Service responsible for generating the greeting message for GET /api/hello.
 */
@Service
public class HelloService {

    private static final Logger log = LoggerFactory.getLogger(HelloService.class);
    static final String GREETING = "Hello from Customer Service";

    /**
     * Returns a {@link HelloResponse} containing the standard greeting message.
     *
     * @return HelloResponse with the greeting message
     */
    public HelloResponse getGreeting() {
        log.info("Generating greeting message");
        return new HelloResponse(GREETING);
    }
}

package com.example.customerservice.controller;

import com.example.customerservice.dto.HelloResponse;
import com.example.customerservice.service.HelloService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller exposing the GET /api/hello greeting endpoint.
 */
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class HelloController {

    private final HelloService helloService;

    /**
     * Returns a greeting message.
     *
     * @return 200 OK with a HelloResponse containing the greeting message
     */
    @GetMapping("/hello")
    public ResponseEntity<HelloResponse> hello() {
        return ResponseEntity.ok(helloService.getGreeting());
    }
}

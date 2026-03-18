package com.example.customerservice.service;

import com.example.customerservice.dto.HelloResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class HelloServiceTest {

    private HelloService helloService;

    @BeforeEach
    void setUp() {
        helloService = new HelloService();
    }

    @Test
    void getGreeting_returnsHelloResponse() {
        HelloResponse response = helloService.getGreeting();
        assertThat(response).isNotNull();
        assertThat(response.getMessage()).isEqualTo(HelloService.GREETING);
    }

    @Test
    void getGreeting_messageEqualsExpectedGreeting() {
        HelloResponse response = helloService.getGreeting();
        assertThat(response.getMessage()).isEqualTo("Hello from Customer Service");
    }

    @Test
    void getGreeting_returnsNewInstanceEachCall() {
        HelloResponse first = helloService.getGreeting();
        HelloResponse second = helloService.getGreeting();
        assertThat(first).isNotSameAs(second);
        assertThat(first.getMessage()).isEqualTo(second.getMessage());
    }
}

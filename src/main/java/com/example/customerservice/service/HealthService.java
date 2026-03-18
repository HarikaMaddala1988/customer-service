package com.example.customerservice.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Service responsible for providing the health status of the application.
 */
@Service
public class HealthService {

    private static final Logger log = LoggerFactory.getLogger(HealthService.class);
    static final String STATUS = "healthy";

    /**
     * Returns the health status string.
     *
     * @return "healthy"
     */
    public String getStatus() {
        log.info("Health check requested");
        return STATUS;
    }
}

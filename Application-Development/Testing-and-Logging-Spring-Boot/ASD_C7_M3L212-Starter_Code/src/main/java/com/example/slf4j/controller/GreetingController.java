package com.example.slf4j.controller;

import com.example.slf4j.service.GreetingService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Controller class to handle greeting requests.
 */
public class GreetingController {
    private static final Logger logger = LoggerFactory.getLogger(GreetingController.class);

    private final GreetingService greetingService;

    /**
     * Constructor initializes the service dependency.
     */
    public GreetingController() {
        this.greetingService = new GreetingService();
    }

    /**
     * Add SLF4J logging to log the handling of requests and responses.
     * Handles requests to generate greetings.
     *
     * @param name the name of the person to greet
     * @return the generated greeting message
     */
    public String sayHello(String name) {
        logger.info("Handling request to greet user: {}", name);

        // Ensure this method calls the updated 'getGreeting' method
        String response = greetingService.getGreeting(name);

        logger.debug("Response generated: {}", response);
        return response;
    }
}

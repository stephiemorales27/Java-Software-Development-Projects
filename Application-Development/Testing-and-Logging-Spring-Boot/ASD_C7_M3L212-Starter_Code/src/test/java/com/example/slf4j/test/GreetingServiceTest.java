package com.example.slf4j.test;

import com.example.slf4j.service.GreetingService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * TODO 6: Write tests to validate the GreetingService functionality.
 */
public class GreetingServiceTest {

    // Instance of GreetingService for testing
    private final GreetingService greetingService = new GreetingService();

    //TODO 6a: Test getGreeting with a valid name input.
    @Test
    void testGetGreetingWithValidName() {
        String result = greetingService.getGreeting("Alice");
        assertEquals("Hello, Alice!", result);
    }
    //TODO 6b: Test getGreeting with an empty name input.
    @Test
    void testGetGreetingWithEmptyName() {
        String result = greetingService.getGreeting("");
        assertEquals("Hello, Guest!", result);
    }
    //TODO 6c: Test getGreeting with a null name input.
    @Test
    void testGetGreetingWithNullName() {
        String result = greetingService.getGreeting(null);
        assertEquals("Hello, Guest!", result);
    }
    //TODO 6d: Test getGreeting with a long name input.
    @Test
    void testGetGreetingWithLongName() {
        String result = greetingService.getGreeting("Maximilianoes");
        assertEquals("Hello, Maximilianoes! You have got a long name.", result);
    }
}

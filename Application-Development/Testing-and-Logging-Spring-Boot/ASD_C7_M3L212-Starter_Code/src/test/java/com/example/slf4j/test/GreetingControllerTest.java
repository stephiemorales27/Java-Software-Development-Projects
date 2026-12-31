package com.example.slf4j.test;

import com.example.slf4j.controller.GreetingController;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * TODO 7: Write tests to validate the GreetingController functionality.
 */
public class GreetingControllerTest {

    // Instance of GreetingController for testing
    private final GreetingController controller = new GreetingController();

    //TODO 7a: Test sayHello with a valid name input.
    @Test
    void testSayHelloWithValidName() {
        String result = controller.sayHello("Alice");
        assertEquals("Hello, Alice!", result);
    }

    //TODO 7b: Test sayHello with an empty name input.
    @Test
    void testSayHelloWithEmptyName() {
        String result = controller.sayHello("");
        assertEquals("Hello, Guest!", result);
    }

    //TODO 7c: Test sayHello with a null name input.
    @Test
    void testSayHelloWithNullName() {
        String result = controller.sayHello(null);
        assertEquals("Hello, Guest!", result);
    }

    //TODO 7d: Test sayHello with a long name input.
    @Test
    void testSayHelloWithLongName() {
        String result = controller.sayHello("Maximilianoes");
        assertEquals("Hello, Maximilianoes! You have got a long name.", result);
    }
}

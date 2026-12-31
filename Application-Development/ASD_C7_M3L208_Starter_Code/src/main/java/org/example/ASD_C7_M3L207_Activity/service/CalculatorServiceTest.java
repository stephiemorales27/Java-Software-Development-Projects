package org.example.ASD_C7_M3L207_Activity.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorServiceTest {

    private final CalculatorService calculatorService = new CalculatorService(); // Instantiate manually

    // Task 2: Testing Valid Operations (± 30 minutes)

    @Test
    void testAddition() {
        // TODO 1: Write a test case to validate addition.
        // Validate that the add operation works correctly for given inputs.
        double result = calculatorService.calculate(5.0, 3.0, "add");
        assertEquals(8.0, result, "5 + 3 should equal 8");
    }

    @Test
    void testSubtraction() {
        // TODO 2: Write a test case to validate subtraction.
        // Validate that the subtract operation works correctly for given inputs.
        double result = calculatorService.calculate(10.0, 4.0, "subtract");
        assertEquals(6.0,result, "10 - 4 should equal 6 ");
    }

    @Test
    void testMultiplication() {
        // TODO 3: Write a test case to validate multiplication.
        // Validate that the multiply operation works correctly for given inputs.
        double result = calculatorService.calculate(3.0, 7.0,"multiply");
        assertEquals(21.0, result, "3 * 7 should equal 21 ");
    }

    @Test
    void testDivision() {
        // TODO 4: Write a test case to validate division.
        // Validate that the divide operation works correctly for given inputs.
        double result = calculatorService.calculate(20.0, 4.0, "divide");
        assertEquals(5.0, result, "20 / 4 should be 5");
    }

    // Task 3: Testing Error Scenarios (± 10 minutes)

    @Test
    void testDivisionByZero() {
        // TODO 5: Write a test case to validate division by zero.
        // Use assertThrows to validate that an IllegalArgumentException is thrown when dividing by zero.
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculatorService.calculate(20.0, 0.0, "divide");
        });
        assertEquals("Cannot divide by zero", exception.getMessage(),
                "Division by zero should throw an IllegalArgumentException");

    }

    @Test
    void testInvalidOperation() {
        // TODO 6: Write a test case to validate an unsupported operation.
        // Ensure an exception is thrown when an invalid operation is passed.
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculatorService.calculate(5.0, 3.0, "invalid");
        });
        assertEquals("Invalid operation", exception.getMessage(),"Invalid operation should throw an IllegalArgumentException");

    }
}

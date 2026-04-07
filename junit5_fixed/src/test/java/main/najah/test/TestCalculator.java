package main.najah.test;

import main.najah.code.Calculator;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Tests")
@TestMethodOrder(OrderAnnotation.class)
@Execution(ExecutionMode.CONCURRENT)
class TestCalculator {

    private static Calculator calculator;

    @BeforeAll
    static void beforeAll() {
        System.out.println("setup complete");
        calculator = new Calculator();
    }

    @AfterAll
    static void afterAll() {
        System.out.println("all calculator tests finished");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("starting calculator test");
    }

    @AfterEach
    void afterEach() {
        System.out.println("calculator test finished");
    }

    @Test
    @Order(1)
    @DisplayName("add should return the sum of all numbers")
    void addValidNumbers() {
        int result = calculator.add(1, 2, 3, 4);
        assertAll(
                () -> assertEquals(10, result),
                () -> assertTrue(result > 0)
        );
    }

    @Test
    @Order(2)
    @DisplayName("add with no numbers should return zero")
    void addWithNoArguments() {
        int result = calculator.add();
        assertAll(
                () -> assertEquals(0, result),
                () -> assertNotEquals(1, result)
        );
    }

    @ParameterizedTest(name = "{0} / {1} = {2}")
    @CsvSource({
            "10,2,5",
            "9,3,3",
            "20,5,4"
    })
    @Order(3)
    @DisplayName("divide should return correct result for valid inputs")
    void divideValidNumbers(int a, int b, int expected) {
        int result = calculator.divide(a, b);
        assertAll(
                () -> assertEquals(expected, result),
                () -> assertTrue(result >= 0)
        );
    }

    @Test
    @Order(4)
    @DisplayName("divide should throw exception when divisor is zero")
    void divideByZero() {
        ArithmeticException exception = assertThrows(ArithmeticException.class,
                () -> calculator.divide(10, 0));
        assertEquals("Cannot divide by zero", exception.getMessage());
    }

    @ParameterizedTest(name = "factorial({0})")
    @ValueSource(ints = {0, 1, 3, 5})
    @Order(5)
    @DisplayName("factorial should finish quickly for valid inputs")
    void factorialValidAndTimeout(int number) {
        int result = assertTimeout(Duration.ofSeconds(1), () -> calculator.factorial(number));
        assertTrue(result >= 1);
    }

    @Test
    @Order(6)
    @DisplayName("factorial of zero should be one")
    void factorialZero() {
        int result = calculator.factorial(0);
        assertAll(
                () -> assertEquals(1, result),
                () -> assertNotEquals(0, result)
        );
    }

    @Test
    @Order(7)
    @DisplayName("factorial should reject negative input")
    void factorialNegativeInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> calculator.factorial(-2));
        assertEquals("Negative input", exception.getMessage());
    }

    @Disabled("Intentional failing test. Fix by changing expected value from 5 to 4.")
    @Test
    @Order(8)
    @DisplayName("intentional failing test example")
    void intentionallyFailingTest() {
        assertEquals(5, calculator.add(2, 2));
    }
}

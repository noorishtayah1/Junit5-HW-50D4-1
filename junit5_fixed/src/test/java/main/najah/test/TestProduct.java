package main.najah.test;

import main.najah.code.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Product Tests")
class TestProduct {

    @Test
    @DisplayName("constructor should store valid name and price")
    void constructorValidInput() {
        Product product = new Product("Laptop", 1000.0);
        assertAll(
                () -> assertEquals("Laptop", product.getName()),
                () -> assertEquals(1000.0, product.getPrice()),
                () -> assertEquals(0.0, product.getDiscount())
        );
    }

    @Test
    @DisplayName("constructor should reject negative price")
    void constructorInvalidInput() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> new Product("Laptop", -1.0));
        assertEquals("Price must be non-negative", exception.getMessage());
    }

    @ParameterizedTest(name = "discount {0}% gives final price {1}")
    @CsvSource({
            "10, 900.0",
            "25, 750.0",
            "50, 500.0"
    })
    @DisplayName("applyDiscount should work for valid values")
    void applyDiscountValid(double discount, double expectedFinalPrice) {
        Product product = new Product("Laptop", 1000.0);
        product.applyDiscount(discount);
        assertAll(
                () -> assertEquals(discount, product.getDiscount()),
                () -> assertEquals(expectedFinalPrice, product.getFinalPrice())
        );
    }

    @ParameterizedTest(name = "invalid discount {0}")
    @ValueSource(doubles = {-5.0, 60.0})
    @DisplayName("applyDiscount should reject invalid values")
    void applyDiscountInvalid(double discount) {
        Product product = new Product("Laptop", 1000.0);
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                () -> product.applyDiscount(discount));
        assertEquals("Invalid discount", exception.getMessage());
    }

    @Test
    @DisplayName("getFinalPrice should return original price when no discount is applied")
    void getFinalPriceWithoutDiscount() {
        Product product = new Product("Phone", 500.0);
        double finalPrice = assertTimeout(Duration.ofSeconds(1), product::getFinalPrice);
        assertAll(
                () -> assertEquals(500.0, finalPrice),
                () -> assertTrue(finalPrice >= 0)
        );
    }

    @Test
    @DisplayName("getter methods should return stored values")
    void getterMethods() {
        Product product = new Product("Tablet", 300.0);
        product.applyDiscount(15.0);
        assertAll(
                () -> assertEquals("Tablet", product.getName()),
                () -> assertEquals(300.0, product.getPrice()),
                () -> assertEquals(15.0, product.getDiscount())
        );
    }
}

package main.najah.test;

import main.najah.code.UserService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("UserService Tests")
class TestUserService {

    private final UserService service = new UserService();

    @ParameterizedTest(name = "valid email: {0}")
    @ValueSource(strings = {"test@gmail.com", "user.name@site.org", "a@b.com"})
    @DisplayName("isValidEmail should accept valid emails")
    void validEmailCases(String email) {
        boolean result = assertTimeout(Duration.ofSeconds(1), () -> service.isValidEmail(email));
        assertAll(
                () -> assertTrue(result),
                () -> assertNotNull(email)
        );
    }

    @ParameterizedTest(name = "invalid email: {0}")
    @NullAndEmptySource
    @ValueSource(strings = {"plainaddress", "user@site", "user.site.com"})
    @DisplayName("isValidEmail should reject invalid emails")
    void invalidEmailCases(String email) {
        boolean result = service.isValidEmail(email);
        assertFalse(result);
    }

    @ParameterizedTest(name = "authenticate({0}, {1}) should be true")
    @CsvSource({"admin,1234"})
    @DisplayName("authenticate should return true for correct credentials")
    void authenticateValid(String username, String password) {
        boolean result = service.authenticate(username, password);
        assertAll(
                () -> assertTrue(result),
                () -> assertEquals("admin", username)
        );
    }

    @ParameterizedTest(name = "authenticate({0}, {1}) should be false")
    @CsvSource({
            "user,1234",
            "admin,wrong",
            "user,wrong"
    })
    @DisplayName("authenticate should return false for invalid credentials")
    void authenticateInvalid(String username, String password) {
        boolean result = service.authenticate(username, password);
        assertAll(
                () -> assertFalse(result),
                () -> assertNotEquals("admin".equals(username) && "1234".equals(password), !result)
        );
    }

    @Test
    @DisplayName("authenticate should return false for null credentials")
    void authenticateNullCredentials() {
        boolean result = service.authenticate(null, null);
        assertAll(
                () -> assertFalse(result),
                () -> assertNotNull(service)
        );
    }
}

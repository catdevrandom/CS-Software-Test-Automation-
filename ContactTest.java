/*
 * Author: Juan Gil
 * Date: 2-15-2026
 * Description: JUnit Tests for Contact Class
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ContactTest {

    @Test
    void testContactSuccess() {
        Contact contact = new Contact("12345", "John", "Doe", "1234567890", "123 Main St");
        assertEquals("12345", contact.getContactId());
        assertEquals("John", contact.getFirstName());
        assertEquals("Doe", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("123 Main St", contact.getAddress());
    }

    @Test
    void testContactIdNull() {
        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "John", "Doe", "1234567890", "Address"));
    }

    @Test
    void testContactIdTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("12345678901", "John", "Doe", "1234567890", "Address"));
    }

    @Test
    void testFirstNameNull() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", null, "Doe", "1234567890", "Address"));
    }

    @Test
    void testFirstNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "JohnLongName", "Doe", "1234567890", "Address"));
    }

    @Test
    void testLastNameNull() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "John", null, "1234567890", "Address"));
    }

    @Test
    void testLastNameTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "John", "DoeLongName", "1234567890", "Address"));
    }

    @Test
    void testPhoneNull() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "John", "Doe", null, "Address"));
    }

    @Test
    void testPhoneNotTenDigits() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "John", "Doe", "12345", "Address"));
    }

    @Test
    void testPhoneNotDigits() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "John", "Doe", "123456789a", "Address"));
    }

    @Test
    void testAddressNull() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "John", "Doe", "1234567890", null));
    }

    @Test
    void testAddressTooLong() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("123", "John", "Doe", "1234567890", "AddressThatIsWayTooLongForTheRequirement"));
    }
}
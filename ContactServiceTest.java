/*
 * Author: Juan Gil
 * Date: 2-15-2026
 * Description: JUnit Tests for Contact Service
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ContactServiceTest {
    private ContactService service;

    @BeforeEach
    void setUp() {
        service = new ContactService();
    }

    @Test
    void testAddContactSuccess() {
        Contact contact = new Contact("1", "John", "Doe", "1234567890", "Address");
        service.addContact(contact);
        assertEquals(contact, service.getContact("1"));
    }

    @Test
    void testAddDuplicateContact() {
        Contact contact1 = new Contact("1", "John", "Doe", "1234567890", "Address");
        service.addContact(contact1);
        Contact contact2 = new Contact("1", "Jane", "Doe", "0987654321", "Address 2");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(contact2));
    }

    @Test
    void testDeleteContactSuccess() {
        Contact contact = new Contact("1", "John", "Doe", "1234567890", "Address");
        service.addContact(contact);
        service.deleteContact("1");
        assertNull(service.getContact("1"));
    }

    @Test
    void testDeleteContactNotFound() {
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("999"));
    }

    @Test
    void testUpdateContactSuccess() {
        Contact contact = new Contact("1", "John", "Doe", "1234567890", "Address");
        service.addContact(contact);
        service.updateContact("1", "Jane", "Smith", "0987654321", "New Address");
        
        Contact updated = service.getContact("1");
        assertEquals("Jane", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("0987654321", updated.getPhone());
        assertEquals("New Address", updated.getAddress());
    }
}
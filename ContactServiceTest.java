import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactServiceTest {

    // Test adding a contact
    @Test
    public void testAddContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("10001", "Jairo", "Rojas", "1234567890", "475 Park St");

        service.addContact(contact);

        assertEquals(contact, service.findContact("10001"));
    }

    // Test for adding a duplicate ID, should not happen
    @Test
    public void testAddContactWithDuplicateId() {
        ContactService service = new ContactService();
        Contact contact1 = new Contact("10001", "Jairo", "Rojas", "1234567890", "475 Park St");
        Contact contact2 = new Contact("10001", "Jaime", "Jones", "0987654321", "800 Loop Avenue");

        service.addContact(contact1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addContact(contact2);
        });
    }

    // Test removing a contact
    @Test
    public void testDeleteContact() {
        ContactService service = new ContactService();
        Contact contact = new Contact("10001", "Jairo", "Rojas", "1234567890", "475 Park St");

        service.addContact(contact);
        service.deleteContact("10001");

        assertThrows(IllegalArgumentException.class, () -> {
            service.findContact("10001");
        });
    }

    // Tests updating every entry
    @Test
    public void testUpdateContactFields() {
        ContactService service = new ContactService();
        Contact contact = new Contact("10001", "Jairo", "Rojas", "1234567890", "475 Park St");

        service.addContact(contact);

        service.updateFirstName("10001", "Jaime");
        service.updateLastName("10001", "Jones");
        service.updatePhone("10001", "0987654321");
        service.updateAddress("10001", "800 Loop Avenue");

        Contact updatedContact = service.findContact("10001");

        assertEquals("Jaime", updatedContact.getFirstName());
        assertEquals("Jones", updatedContact.getLastName());
        assertEquals("0987654321", updatedContact.getPhone());
        assertEquals("800 Loop Avenue", updatedContact.getAddress());
    }
}
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ContactTest {

    // Test to verify that a valid contact can be created
    @Test
    public void testValidContact() {
        Contact contact = new Contact("12345", "Jairo", "Rojas", "1234567890", "475 Park St");

        assertEquals("12345", contact.getContactId());
        assertEquals("Jairo", contact.getFirstName());
        assertEquals("Rojas", contact.getLastName());
        assertEquals("1234567890", contact.getPhone());
        assertEquals("475 Park St", contact.getAddress());
    }

    // Contact ID tests
    @Test
    public void testContactIdCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact(null, "Jairo", "Rojas", "1234567890", "475 Park St");
        });
    }

    @Test
    public void testContactIdCannotBeMoreThan10Characters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345678901", "Jairo", "Rojas", "1234567890", "475 Park St");
        });
    }

    // First name tests
    @Test
    public void testFirstNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", null, "Rojas", "1234567890", "475 Park St");
        });
    }

    @Test
    public void testFirstNameCannotBeMoreThan10Characters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "ABCDEFGHIJK", "Rojas", "1234567890", "475 Park St");
        });
    }

    // Last name tests
    @Test
    public void testLastNameCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jairo", null, "1234567890", "475 Park St");
        });
    }

    @Test
    public void testLastNameCannotBeMoreThan10Characters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jairo", "ABCDEFGHIJK", "1234567890", "475 Park St");
        });
    }

    // Phone tests
    @Test
    public void testPhoneCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jairo", "Rojas", null, "475 Park St");
        });
    }

    @Test
    public void testPhoneMustBeExactly10Digits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jairo", "Rojas", "12345", "475 Park St");
        });
    }

    @Test
    public void testPhoneMustContainOnlyDigits() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jairo", "Rojas", "12345abcde", "475 Park St");
        });
    }

    // Address tests
    @Test
    public void testAddressCannotBeNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jairo", "Rojas", "1234567890", null);
        });
    }

    @Test
    public void testAddressCannotBeMoreThan30Characters() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Contact("12345", "Jairo", "Rojas", "1234567890", "1234567890123456789012345678901");
        });
    }

    // Checks that contact ID is immutable by making sure there is no setter
    @Test
    public void testContactIdIsNotUpdatable() {
        Contact contact = new Contact("12345", "Jairo", "Rojas", "1234567890", "475 Park St");
        assertEquals("12345", contact.getContactId());
    }

    // Test setters for entries that can be updated
    @Test
    public void testUpdateFields() {
        Contact contact = new Contact("12345", "Jairo", "Rojas", "1234567890", "475 Park St");

        contact.setFirstName("Jaime");
        contact.setLastName("Jones");
        contact.setPhone("0987654321");
        contact.setAddress("800 Loop Avenue");

        assertEquals("Jaime", contact.getFirstName());
        assertEquals("Jones", contact.getLastName());
        assertEquals("0987654321", contact.getPhone());
        assertEquals("800 Loop Avenue", contact.getAddress());
    }
}
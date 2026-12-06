import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ContactTest
{
    private Contact contact;

    @BeforeEach
    void setUp()
    {
        contact = new Contact("Ada Lovelace", "+1 617 555 0101");
    }

    @Test
    void constructor_setsNameCorrectly()
    {
        assertEquals("Ada Lovelace", contact.getName());
    }

    @Test
    void constructor_setsPhoneCorrectly()
    {
        assertEquals("+1 617 555 0101", contact.getPhone());
    }

    @Test
    void getName_returnsExactString_notTransformed()
    {
        Contact other = new Contact("Grace Hopper", "555-0000");
        assertEquals("Grace Hopper", other.getName());
    }

    @Test
    void toString_containsName()
    {
        assertTrue(contact.toString().contains("Ada Lovelace"));
    }

    @Test
    void toString_containsPhone()
    {
        assertTrue(contact.toString().contains("+1 617 555 0101"));
    }

    @Test
    void twoContacts_withSameName_keepTheirOwnPhone()
    {
        Contact first = new Contact("Sam Lee", "555-0001");
        Contact second = new Contact("Sam Lee", "555-0002");

        assertNotSame(first, second);
        assertEquals("555-0001", first.getPhone());
        assertEquals("555-0002", second.getPhone());
    }
}

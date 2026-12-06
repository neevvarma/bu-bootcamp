import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ContactManager
{
    private Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact)
    {
        contacts.put(contact.getName().toLowerCase(), contact);
    }

    public Contact findContact(String name)
    {
        return contacts.get(name.toLowerCase());
    }

    public boolean removeContact(String name)
    {
        return contacts.remove(name.toLowerCase()) != null;
    }

    public List<Contact> getSortedContacts()
    {
        List<Contact> list = new ArrayList<>(contacts.values());
        Collections.sort(list, Comparator.comparing(Contact::getName, String.CASE_INSENSITIVE_ORDER));
        return list;
    }

    public void printAll(String title)
    {
        System.out.println(title);

        for (Contact contact : getSortedContacts())
        {
            System.out.println(contact);
        }
    }

    public static void main(String[] args)
    {
        ContactManager manager = new ContactManager();

        manager.addContact(new Contact("Maya Patel", "555-0101", "maya@example.com"));
        manager.addContact(new Contact("Sam Lee", "555-0102", "sam@example.com"));
        manager.addContact(new Contact("Alex Kim", "555-0103", "alex@example.com"));
        manager.addContact(new Contact("Jordan Brooks", "555-0104", "jordan@example.com"));

        manager.printAll("All contacts sorted by name:");

        Contact found = manager.findContact("sam lee");

        if (found != null)
        {
            System.out.println("Found: " + found);
        }

        if (manager.findContact("Chris Wong") == null)
        {
            System.out.println("Chris Wong was not found.");
        }

        if (manager.removeContact("Jordan Brooks"))
        {
            System.out.println("Removed Jordan Brooks.");
        }

        manager.printAll("Contacts after removing Jordan:");
    }
}

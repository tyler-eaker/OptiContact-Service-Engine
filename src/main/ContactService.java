/*
 * Artifact Two - ContactService.java
 * Tyler Eaker
 * SNHU CS-499
 * December 2025
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Service class for managing Contact objects.
 * <p>
 * This class provides a high-level API for creating, retrieving, updating,
 * and deleting contacts (CRUD). It maintains contacts in an in-memory
 * list for ordering and a hash map for O(1) retrieval performance.
 * </p>
 */
public class ContactService {

  /**
   * Primary in-memory store for contacts, preserving insertion order.
   * Used when iterating over all contacts or for index-based retrieval in tests.
   */
  private final List<Contact> contactList = new ArrayList<>();

  /**
   * Supplementary index from contact ID to Contact for efficient lookups.
   * This replaces the previous O(n) linear search with an O(1) map lookup
   * on average, which scales much better as the number of contacts grows.
   */
  private final Map<String, Contact> contactIndex = new HashMap<>();

  /**
   * Creates a new Contact with a system-generated unique ID and adds it
   * to the service.
   */
  public void newContact() {
    Contact contact = new Contact(newUniqueId());
    contactList.add(contact);
    contactIndex.put(contact.getContactId(), contact);
  }

  /**
   * Creates a new Contact with the given first name.
   *
   * @param firstname the first name to assign
   */
  public void newContact(String firstname) {
    Contact contact = new Contact(newUniqueId(), firstname);
    contactList.add(contact);
    contactIndex.put(contact.getContactId(), contact);
  }

  /**
   * Creates a new Contact with the given first and last name.
   *
   * @param firstname the first name to assign
   * @param lastname  the last name to assign
   */
  public void newContact(String firstname, String lastname) {
    Contact contact = new Contact(newUniqueId(), firstname, lastname);
    contactList.add(contact);
    contactIndex.put(contact.getContactId(), contact);
  }

  /**
   * Creates a new Contact with name and phone number.
   *
   * @param firstname   the first name to assign
   * @param lastname    the last name to assign
   * @param phonenumber the phone number to assign
   */
  public void newContact(String firstname, String lastname,
                         String phonenumber) {
    Contact contact =
        new Contact(newUniqueId(), firstname, lastname, phonenumber);
    contactList.add(contact);
    contactIndex.put(contact.getContactId(), contact);
  }

  /**
   * Creates a fully-populated Contact record.
   *
   * @param firstname   the first name to assign
   * @param lastname    the last name to assign
   * @param phonenumber the phone number to assign
   * @param address     the address to assign
   */
  public void newContact(String firstname, String lastname, String phonenumber,
                         String address) {
    Contact contact =
        new Contact(newUniqueId(), firstname, lastname, phonenumber, address);
    contactList.add(contact);
    contactIndex.put(contact.getContactId(), contact);
  }

  /**
   * Deletes the contact with the specified ID.
   *
   * @param id the ID of the contact to remove
   * @throws ContactNotFoundException if there is no contact with the given ID
   */
  public void deleteContact(String id) throws ContactNotFoundException {
    Contact contact = searchForContact(id);
    contactList.remove(contact);
    contactIndex.remove(id);
  }

  /**
   * Updates the first name of the contact with the specified ID.
   *
   * @param id        the ID of the contact to update
   * @param firstName the new first name
   * @throws ContactNotFoundException if the contact cannot be found
   * @throws IllegalArgumentException if the new first name is invalid
   */
  public void updateFirstName(String id, String firstName)
      throws ContactNotFoundException {
    searchForContact(id).updateFirstName(firstName);
  }

  /**
   * Updates the last name of the contact with the specified ID.
   *
   * @param id       the ID of the contact to update
   * @param lastName the new last name
   * @throws ContactNotFoundException if the contact cannot be found
   * @throws IllegalArgumentException if the new last name is invalid
   */
  public void updateLastName(String id, String lastName)
      throws ContactNotFoundException {
    searchForContact(id).updateLastName(lastName);
  }

  /**
   * Updates the phone number of the contact with the specified ID.
   *
   * @param id          the ID of the contact to update
   * @param phoneNumber the new phone number
   * @throws ContactNotFoundException if the contact cannot be found
   * @throws IllegalArgumentException if the new phone number is invalid
   */
  public void updatePhoneNumber(String id, String phoneNumber)
      throws ContactNotFoundException {
    searchForContact(id).updatePhoneNumber(phoneNumber);
  }

  /**
   * Updates the address of the contact with the specified ID.
   *
   * @param id      the ID of the contact to update
   * @param address the new address
   * @throws ContactNotFoundException if the contact cannot be found
   * @throws IllegalArgumentException if the new address is invalid
   */
  public void updateAddress(String id, String address)
      throws ContactNotFoundException {
    searchForContact(id).updateAddress(address);
  }

  /**
   * Returns the list of all contacts managed by this service.
   * <p>
   * The list preserves insertion order and is primarily used by the tests.
   * Callers should treat the returned list as read-only.
   *
   * @return the list of contacts
   */
  protected List<Contact> getContactList() { return contactList; }

  /**
   * Generates a new unique contact ID.
   * <p>
   * The ID is derived from a randomly generated UUID and truncated to
   * the maximum contact ID length defined in ContactConfig.
   * This fixes the previous bug that accidentally used the
   * ContactService.toString() length when creating the substring.
   *
   * @return a unique string ID of configured length
   */
  private String newUniqueId() {
    String uuid = UUID.randomUUID().toString().replace("-", "");
    int maxLength = ContactConfig.CONTACT_ID_LENGTH;
    return uuid.substring(0, Math.min(uuid.length(), maxLength));
  }

  /**
   * Looks up a contact by ID using the internal index.
   *
   * @param id the contact ID to find
   * @return the Contact object
   * @throws ContactNotFoundException if the contact does not exist
   */
  private Contact searchForContact(String id) throws ContactNotFoundException {
    Contact contact = contactIndex.get(id);
    if (contact == null) {
      // More specific and descriptive than the previous generic Exception.
      throw new ContactNotFoundException(id);
    }
    return contact;
  }
}
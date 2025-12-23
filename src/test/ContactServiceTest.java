/*
 * Artifact Two - ContactServiceTest.java
 * Tyler Eaker
 * SNHU CS-499
 * December 2025
 */

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashSet;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the {@link ContactService} class.
 * <p>
 * This class verifies the CRUD operations of the service layer:
 * 1. Creating new contacts with various parameters.
 * 2. Ensuring generated IDs are unique and formatted correctly.
 * 3. Updating existing contacts (and handling "not found" errors).
 * 4. Deleting contacts.
 * </p>
 */
public class ContactServiceTest {
  protected String contactId, firstNameTest, lastNameTest, phoneNumberTest,
      addressTest;
  protected String tooLongContactId, tooLongFirstName, tooLongLastName,
      tooLongPhoneNumber, tooShortPhoneNumber, tooLongAddress;

  /**
   * Sets up test data before each test execution.
   */
  @BeforeEach
  void setUp() {
    contactId = "10293A475F";
    firstNameTest = "John";
    lastNameTest = "Smith";
    phoneNumberTest = "5553331234";
    addressTest = "1 Audrey Jersey City NJ 07305";
    
    // Invalid data inputs
    tooLongContactId = "112233445566778899";
    tooLongFirstName = "John Jacob Jingle";
    tooLongLastName = "-heimer Schmidt";
    tooLongPhoneNumber = "55512341234";
    tooShortPhoneNumber = "1234567";
    tooLongAddress = "1 Audrey Zapp Drive, Jersey City, NJ 07305";
  }

  /**
   * Tests the creation of new contacts via the overloaded newContact() methods.
   * Verifies that:
   * - A unique ID is always generated (assertNotNull).
   * - Fields passed to the constructor are set correctly.
   * - Fields NOT passed remain null.
   */
  @Test
  void newContactTest() {
    ContactService service = new ContactService();

    // 1) Contact created with only an auto-generated ID
    service.newContact();
    assertAll(
        "service newContact()",
        () -> assertNotNull(service.getContactList().get(0).getContactId()),
        () -> assertNull(service.getContactList().get(0).getFirstName()),
        () -> assertNull(service.getContactList().get(0).getLastName()),
        () -> assertNull(service.getContactList().get(0).getPhoneNumber()),
        () -> assertNull(service.getContactList().get(0).getAddress()));

    // 2) Contact created with ID + first name
    service.newContact(firstNameTest);
    assertAll(
        "service newContact(firstName)",
        () -> assertNotNull(service.getContactList().get(1).getContactId()),
        () -> assertEquals(firstNameTest,
                           service.getContactList().get(1).getFirstName()),
        () -> assertNull(service.getContactList().get(1).getLastName()),
        () -> assertNull(service.getContactList().get(1).getPhoneNumber()),
        () -> assertNull(service.getContactList().get(1).getAddress()));

    // 3) Contact created with ID + full name
    service.newContact(firstNameTest, lastNameTest);
    assertAll(
        "service newContact(firstName, lastName)",
        () -> assertNotNull(service.getContactList().get(2).getContactId()),
        () -> assertEquals(firstNameTest,
                           service.getContactList().get(2).getFirstName()),
        () -> assertEquals(lastNameTest,
                           service.getContactList().get(2).getLastName()),
        () -> assertNull(service.getContactList().get(2).getPhoneNumber()),
        () -> assertNull(service.getContactList().get(2).getAddress()));

    // 4) Contact created with ID + full name + phone number
    service.newContact(firstNameTest, lastNameTest, phoneNumberTest);
    assertAll(
        "service newContact(firstName, lastName, phoneNumber)",
        () -> assertNotNull(service.getContactList().get(3).getContactId()),
        () -> assertEquals(firstNameTest,
                           service.getContactList().get(3).getFirstName()),
        () -> assertEquals(lastNameTest,
                           service.getContactList().get(3).getLastName()),
        () -> assertEquals(phoneNumberTest,
                           service.getContactList().get(3).getPhoneNumber()),
        () -> assertNull(service.getContactList().get(3).getAddress()));

    // 5) Fully populated contact
    service.newContact(firstNameTest, lastNameTest, phoneNumberTest,
                       addressTest);
    assertAll(
        "service newContact(firstName, lastName, phoneNumber, address)",
        () -> assertNotNull(service.getContactList().get(4).getContactId()),
        () -> assertEquals(firstNameTest,
                           service.getContactList().get(4).getFirstName()),
        () -> assertEquals(lastNameTest,
                           service.getContactList().get(4).getLastName()),
        () -> assertEquals(phoneNumberTest,
                           service.getContactList().get(4).getPhoneNumber()),
        () -> assertEquals(addressTest,
                           service.getContactList().get(4).getAddress()));
  }

  /**
   * Tests that the service generates unique IDs.
   * <p>
   * Generates a batch of 100 contacts and uses a Set to ensure that
   * no duplicate ID strings are returned. Also verifies length constraints.
   * </p>
   */
  @Test
  void uniqueIdGenerationTest() {
    ContactService service = new ContactService();
    Set<String> ids = new HashSet<>();

    // Generate a batch of contacts and verify that each ID is unique,
    // non-null, and within the configured maximum length.
    for (int i = 0; i < 100; i++) {
      service.newContact();
      String id = service.getContactList().get(i).getContactId();
      assertNotNull(id, "Generated contact ID should not be null");
      assertTrue(id.length() <= ContactConfig.CONTACT_ID_LENGTH,
                 "Contact ID should respect configured max length");
      assertFalse(ids.contains(id), "Duplicate contact ID generated: " + id);
      ids.add(id);
    }
  }

  /**
   * Tests the delete functionality.
   * Expects success for existing IDs and exceptions for non-existent IDs.
   */
  @Test
  void deleteContactTest() throws ContactNotFoundException {
    ContactService service = new ContactService();
    service.newContact();
    
    // 1. Try to delete a random ID that doesn't exist -> Should throw
    assertThrows(ContactNotFoundException.class,
                 () -> service.deleteContact(contactId));
                 
    // 2. Delete the valid contact created above -> Should succeed
    assertAll(() -> service.deleteContact(
                    service.getContactList().get(0).getContactId()));
  }

  /**
   * Tests updating a contact's first name.
   * Verifies:
   * - Valid updates persist.
   * - Invalid names (too long/null) throw IllegalArgumentException.
   * - Non-existent IDs throw ContactNotFoundException.
   */
  @Test
  void updateFirstNameTest() throws ContactNotFoundException {
    ContactService service = new ContactService();
    service.newContact();
    
    // Successful update
    service.updateFirstName(service.getContactList().get(0).getContactId(),
                            firstNameTest);
    assertEquals(firstNameTest, service.getContactList().get(0).getFirstName());
    
    // Failure: Too long
    assertThrows(IllegalArgumentException.class,
                 () -> service.updateFirstName(
                       service.getContactList().get(0).getContactId(),
                       tooLongFirstName));
                       
    // Failure: Null
    assertThrows(IllegalArgumentException.class,
                 () -> service.updateFirstName(
                       service.getContactList().get(0).getContactId(), null));
                       
    // Failure: Contact not found
    assertThrows(ContactNotFoundException.class,
                 () -> service.updateFirstName(contactId, firstNameTest));
  }

  /**
   * Tests updating a contact's last name.
   * Covers valid updates, validation failures, and missing ID lookups.
   */
  @Test
  void updateLastNameTest() throws ContactNotFoundException {
    ContactService service = new ContactService();
    service.newContact();
    service.updateLastName(service.getContactList().get(0).getContactId(),
                           lastNameTest);
    assertEquals(lastNameTest, service.getContactList().get(0).getLastName());
    
    assertThrows(IllegalArgumentException.class,
                 () -> service.updateLastName(
                       service.getContactList().get(0).getContactId(),
                       tooLongLastName));
    assertThrows(IllegalArgumentException.class,
                 () -> service.updateLastName(
                       service.getContactList().get(0).getContactId(), null));
    assertThrows(ContactNotFoundException.class,
                 () -> service.updateLastName(contactId, lastNameTest));
  }

  /**
   * Tests updating a contact's phone number.
   * Covers valid updates, length errors, non-numeric errors, and missing IDs.
   */
  @Test
  void updatePhoneNumberTest() throws ContactNotFoundException {
    ContactService service = new ContactService();
    service.newContact();
    service.updatePhoneNumber(service.getContactList().get(0).getContactId(),
                              phoneNumberTest);
    assertEquals(phoneNumberTest,
                 service.getContactList().get(0).getPhoneNumber());
    
    // Too long
    assertThrows(IllegalArgumentException.class,
                 () -> service.updatePhoneNumber(
                       service.getContactList().get(0).getContactId(),
                       tooLongPhoneNumber));
    // Too short
    assertThrows(IllegalArgumentException.class,
                 () -> service.updatePhoneNumber(
                       service.getContactList().get(0).getContactId(),
                       tooShortPhoneNumber));
    // Non-numeric (passing a name instead of digits)
    assertThrows(IllegalArgumentException.class,
                 () -> service.updatePhoneNumber(
                       service.getContactList().get(0).getContactId(),
                       lastNameTest));
    // Contact not found
    assertThrows(ContactNotFoundException.class,
                 () -> service.updatePhoneNumber(contactId, lastNameTest));
  }

  /**
   * Tests updating a contact's address.
   * Covers valid updates, validation failures, and missing ID lookups.
   */
  @Test
  void updateAddressTest() throws ContactNotFoundException {
    ContactService service = new ContactService();
    service.newContact();
    service.updateAddress(service.getContactList().get(0).getContactId(),
                          addressTest);
    assertEquals(addressTest, service.getContactList().get(0).getAddress());
    
    assertThrows(IllegalArgumentException.class,
                 () -> service.updateAddress(
                       service.getContactList().get(0).getContactId(),
                       tooLongAddress));
    assertThrows(IllegalArgumentException.class,
                 () -> service.updateAddress(
                       service.getContactList().get(0).getContactId(), null));
    assertThrows(ContactNotFoundException.class,
                 () -> service.updateAddress(contactId, addressTest));
  }
}
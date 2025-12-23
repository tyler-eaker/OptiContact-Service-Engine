/*
 * Artifact Two - ContactTest.java
 * Tyler Eaker
 * SNHU CS-499
 * December 2025
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for the {@link Contact} class.
 * <p>
 * This test suite verifies:
 * 1. Constructor behavior (creating objects with various levels of detail).
 * 2. Field validation logic (ensuring invalid inputs throw exceptions).
 * 3. Getter/Setter correctness.
 * </p>
 */
public class ContactTest {
  // Test data placeholders
  protected String contactId, firstNameTest, lastNameTest, phoneNumberTest,
      addressTest;
  protected String tooLongContactId, tooLongFirstName, tooLongLastName,
      tooLongPhoneNumber, tooShortPhoneNumber, tooLongAddress;

  /**
   * Sets up test data before each test execution.
   * Initializes valid strings and strings that intentionally violate
   * validation rules (e.g., too long, too short).
   */
  @BeforeEach
  void setUp() {
    contactId = "1029F847A6";
    firstNameTest = "John";
    lastNameTest = "Smith";
    phoneNumberTest = "5553331234";
    addressTest = "1 Audrey Jersey City NJ 07305";
    
    // Invalid data for negative testing
    tooLongContactId = "112233445566778899";
    tooLongFirstName = "John Jacob Jingle"; // > 10 chars
    tooLongLastName = "-heimer Schmidt";    // > 10 chars
    tooLongPhoneNumber = "55512341234";     // > 10 digits
    tooShortPhoneNumber = "1234567";        // < 10 digits
    tooLongAddress = "1 Audrey Zapp Drive, Jersey City, NJ 07305"; // > 30 chars
  }

  /**
   * Verifies that the default constructor initializes a Contact object correctly.
   * With the new implementation, all fields should start as null.
   */
  @Test
  void contactTest() {
    Contact contact = new Contact();
    assertAll("constructor",
              () -> assertNull(contact.getContactId()),
              () -> assertNull(contact.getFirstName()),
              () -> assertNull(contact.getLastName()),
              () -> assertNull(contact.getPhoneNumber()),
              () -> assertNull(contact.getAddress()));
  }

  /**
   * Verifies the constructor that takes only a Contact ID.
   */
  @Test
  void contactIdConstructorTest() {
    Contact contact = new Contact(contactId);
    assertAll("constructor one",
              () -> assertEquals(contactId, contact.getContactId()),
              () -> assertNull(contact.getFirstName()),
              () -> assertNull(contact.getLastName()),
              () -> assertNull(contact.getPhoneNumber()),
              () -> assertNull(contact.getAddress()));
  }

  /**
   * Verifies the constructor that takes an ID and First Name.
   */
  @Test
  void contactIdAndFirstNameConstructorTest() {
    Contact contact = new Contact(contactId, firstNameTest);
    assertAll("constructor two",
              () -> assertEquals(contactId, contact.getContactId()),
              () -> assertEquals(firstNameTest, contact.getFirstName()),
              () -> assertNull(contact.getLastName()),
              () -> assertNull(contact.getPhoneNumber()),
              () -> assertNull(contact.getAddress()));
  }

  /**
   * Verifies the constructor that takes ID, First Name, and Last Name.
   */
  @Test
  void contactIdAndFullNameConstructorTest() {
    Contact contact = new Contact(contactId, firstNameTest, lastNameTest);
    assertAll("constructor three",
              () -> assertEquals(contactId, contact.getContactId()),
              () -> assertEquals(firstNameTest, contact.getFirstName()),
              () -> assertEquals(lastNameTest, contact.getLastName()),
              () -> assertNull(contact.getPhoneNumber()),
              () -> assertNull(contact.getAddress()));
  }

  /**
   * Verifies the constructor that takes ID, Full Name, and Phone Number.
   */
  @Test
  void contactIdFullNamePhoneNumberConstructorTest() {
    Contact contact =
        new Contact(contactId, firstNameTest, lastNameTest, phoneNumberTest);
    assertAll("constructor four",
              () -> assertEquals(contactId, contact.getContactId()),
              () -> assertEquals(firstNameTest, contact.getFirstName()),
              () -> assertEquals(lastNameTest, contact.getLastName()),
              () -> assertEquals(phoneNumberTest, contact.getPhoneNumber()),
              () -> assertNull(contact.getAddress()));
  }

  /**
   * Verifies the fully initializing constructor (ID, Name, Phone, Address).
   */
  @Test
  void allTheProperThingsConstructorTest() {
    Contact contact = new Contact(contactId, firstNameTest, lastNameTest,
                                  phoneNumberTest, addressTest);
    assertAll("constructor all",
              () -> assertEquals(contactId, contact.getContactId()),
              () -> assertEquals(firstNameTest, contact.getFirstName()),
              () -> assertEquals(lastNameTest, contact.getLastName()),
              () -> assertEquals(phoneNumberTest, contact.getPhoneNumber()),
              () -> assertEquals(addressTest, contact.getAddress()));
  }

  /**
   * Tests the updateFirstName method.
   * Expects:
   * 1. Success when name is valid.
   * 2. IllegalArgumentException when name is null.
   * 3. IllegalArgumentException when name is too long.
   */
  @Test
  void updateFirstNameTest() {
    Contact contact = new Contact();
    contact.updateFirstName(firstNameTest);
    assertAll(
        "first name",
        () -> assertEquals(firstNameTest, contact.getFirstName()),
        () -> assertThrows(IllegalArgumentException.class,
                           () -> contact.updateFirstName(null)),
        () -> assertThrows(IllegalArgumentException.class,
                           () -> contact.updateFirstName(tooLongFirstName)));
  }

  /**
   * Tests the updateLastName method.
   * Expects exceptions for null or too-long inputs.
   */
  @Test
  void updateLastNameTest() {
    Contact contact = new Contact();
    contact.updateLastName(lastNameTest);
    assertAll(
        "last name",
        () -> assertEquals(lastNameTest, contact.getLastName()),
        () -> assertThrows(IllegalArgumentException.class,
                           () -> contact.updateLastName(null)),
        () -> assertThrows(IllegalArgumentException.class,
                           () -> contact.updateLastName(tooLongFirstName)));
  }

  /**
   * Tests the updatePhoneNumber method.
   * Expects exceptions for:
   * - Null input
   * - Too long input
   * - Too short input
   * - Non-numeric input (e.g., passing an ID string)
   */
  @Test
  void updatePhoneNumberTest() {
    Contact contact = new Contact();
    contact.updatePhoneNumber(phoneNumberTest);
    assertAll("phone number",
              () -> assertEquals(phoneNumberTest, contact.getPhoneNumber()),
              () -> assertThrows(IllegalArgumentException.class,
                                 () -> contact.updatePhoneNumber(null)),
              () -> assertThrows(
                  IllegalArgumentException.class,
                  () -> contact.updatePhoneNumber(tooLongPhoneNumber)),
              () -> assertThrows(
                  IllegalArgumentException.class,
                  () -> contact.updatePhoneNumber(tooShortPhoneNumber)),
              () -> assertThrows(IllegalArgumentException.class,
                                 () -> contact.updatePhoneNumber(contactId)));
  }

  /**
   * Tests the updateAddress method.
   * Expects exceptions for null or too-long inputs.
   */
  @Test
  void updateAddressTest() {
    Contact contact = new Contact();
    contact.updateAddress(addressTest);
    assertAll("phone number",
              () -> assertEquals(addressTest, contact.getAddress()),
              () -> assertThrows(IllegalArgumentException.class,
                                 () -> contact.updateAddress(null)),
              () -> assertThrows(IllegalArgumentException.class,
                                 () -> contact.updateAddress(tooLongAddress)));
  }

  /**
   * Tests the updateContactId method.
   * Note: While Service handles ID generation, the Contact object itself
   * must validate any ID assigned to it.
   */
  @Test
  void updateContactIdTest() {
    Contact contact = new Contact();
    contact.updateContactId(contactId);
    assertAll(
        "contact ID",
        () -> assertEquals(contactId, contact.getContactId()),
        () -> assertThrows(IllegalArgumentException.class,
                           () -> contact.updateContactId(null)),
        () -> assertThrows(IllegalArgumentException.class,
                           () -> contact.updateContactId(tooLongContactId)));
  }
}
/*
 * Artifact Two - Contact.java
 * Tyler Eaker
 * SNHU CS-499
 * December 2025
 */

/**
 * Represents a contact entity containing personal details.
 * <p>
 * This class serves as the core data model. It enforces validation rules
 * for field lengths and null checks directly within its setters (update methods).
 * Field constraints are loaded from the {@link ContactConfig} class to avoid
 * hard-coding magic numbers.
 * </p>
 */
public class Contact {

  /*
   * NOTE ABOUT FIELD LENGTHS:
   * -------------------------
   * The maximum lengths for each field are now configured centrally in
   * ContactConfig. This removes "magic numbers" from the class
   * and makes it possible to tune constraints via a properties file.
   */
  private static final int CONTACT_PHONENUM_LENGTH =
      ContactConfig.CONTACT_PHONENUM_LENGTH;
  private static final int CONTACT_ID_LENGTH = ContactConfig.CONTACT_ID_LENGTH;
  private static final int CONTACT_FNAME_LENGTH =
      ContactConfig.CONTACT_FNAME_LENGTH;
  private static final int CONTACT_LNAME_LENGTH =
      ContactConfig.CONTACT_LNAME_LENGTH;
  private static final int CONTACT_ADDRESS_LENGTH =
      ContactConfig.CONTACT_ADDRESS_LENGTH;

  private String contactId;
  private String firstName;
  private String lastName;
  private String phoneNumber;
  private String address;

  /**
   * Default constructor.
   * <p>
   * Previously, this constructor populated all fields with placeholder
   * values. Now, it intentionally leaves all fields null so that the
   * absence of a value is explicit. Callers should populate required
   * fields using the update methods or parameterized constructors.
   * </p>
   */
  Contact() {
    // All fields start out as null by design.
  }

  /**
   * Constructs a Contact with a required unique ID.
   * Other fields are left null and can be filled in later.
   *
   * @param contactId the unique identifier for this contact
   */
  Contact(String contactId) {
    updateContactId(contactId);
  }

  /**
   * Constructs a Contact with an ID and first name.
   * Remaining fields are left null explicitly.
   *
   * @param contactId the unique identifier for this contact
   * @param firstName the contact's first name
   */
  Contact(String contactId, String firstName) {
    updateContactId(contactId);
    updateFirstName(firstName);
  }

  /**
   * Constructs a Contact with ID, first name, and last name.
   * Phone number and address remain null until set.
   *
   * @param contactId the unique identifier for this contact
   * @param firstName the contact's first name
   * @param lastName  the contact's last name
   */
  Contact(String contactId, String firstName, String lastName) {
    updateContactId(contactId);
    updateFirstName(firstName);
    updateLastName(lastName);
  }

  /**
   * Constructs a Contact with ID, full name, and phone number.
   * Address remains null until set.
   *
   * @param contactId   the unique identifier for this contact
   * @param firstName   the contact's first name
   * @param lastName    the contact's last name
   * @param phoneNumber the contact's phone number
   */
  Contact(String contactId, String firstName, String lastName,
          String phoneNumber) {
    updateContactId(contactId);
    updateFirstName(firstName);
    updateLastName(lastName);
    updatePhoneNumber(phoneNumber);
  }

  /**
   * Fully-initializing constructor for a complete Contact record.
   *
   * @param contactId   the unique identifier for this contact
   * @param firstName   the contact's first name
   * @param lastName    the contact's last name
   * @param phoneNumber the contact's phone number
   * @param address     the contact's address
   */
  Contact(String contactId, String firstName, String lastName,
          String phoneNumber, String address) {
    updateContactId(contactId);
    updateFirstName(firstName);
    updateLastName(lastName);
    updatePhoneNumber(phoneNumber);
    updateAddress(address);
  }

  // =========================================================================
  // Getters
  // =========================================================================

  protected final String getContactId() { return contactId; }

  protected final String getFirstName() { return firstName; }

  protected final String getLastName() { return lastName; }

  protected final String getPhoneNumber() { return phoneNumber; }

  protected final String getAddress() { return address; }

  // =========================================================================
  // Setters / Update Methods with Validation
  // =========================================================================

  /**
   * Updates the first name after validating against length constraints.
   *
   * @param firstName the new first name
   * @throws IllegalArgumentException if null or longer than allowed length
   */
  protected void updateFirstName(String firstName) {
    if (firstName == null) {
      throw new IllegalArgumentException("First name cannot be empty");
    } else if (firstName.length() > CONTACT_FNAME_LENGTH) {
      throw new IllegalArgumentException("First name cannot be longer than " +
                                         CONTACT_FNAME_LENGTH + " characters");
    } else {
      this.firstName = firstName;
    }
  }

  /**
   * Updates the last name after validating against length constraints.
   *
   * @param lastName the new last name
   * @throws IllegalArgumentException if null or longer than allowed length
   */
  protected void updateLastName(String lastName) {
    if (lastName == null) {
      throw new IllegalArgumentException("Last name cannot be empty");
    } else if (lastName.length() > CONTACT_LNAME_LENGTH) {
      throw new IllegalArgumentException("Last name cannot be longer than " +
                                         CONTACT_LNAME_LENGTH + " characters");
    } else {
      this.lastName = lastName;
    }
  }

  /**
   * Updates the phone number.
   * Validates that the number is exactly the required length and contains only digits.
   *
   * @param phoneNumber the new phone number string
   * @throws IllegalArgumentException if null, incorrect length, or non-numeric
   */
  protected void updatePhoneNumber(String phoneNumber) {
    String regex = "[0-9]+";
    if (phoneNumber == null) {
      throw new IllegalArgumentException("Phone number cannot be empty.");
    } else if (phoneNumber.length() != CONTACT_PHONENUM_LENGTH) {
      throw new IllegalArgumentException(
          "Phone number length invalid. Ensure it is " +
          CONTACT_PHONENUM_LENGTH + " digits.");
    } else if (!phoneNumber.matches(regex)) {
      throw new IllegalArgumentException(
          "Phone number cannot have anything but numbers");
    } else {
      this.phoneNumber = phoneNumber;
    }
  }

  /**
   * Updates the address after validating against length constraints.
   *
   * @param address the new address string
   * @throws IllegalArgumentException if null or longer than allowed length
   */
  protected void updateAddress(String address) {
    if (address == null) {
      throw new IllegalArgumentException("Address cannot be empty");
    } else if (address.length() > CONTACT_ADDRESS_LENGTH) {
      throw new IllegalArgumentException("Address cannot be longer than " +
                                         CONTACT_ADDRESS_LENGTH +
                                         " characters");
    } else {
      this.address = address;
    }
  }

  /**
   * Updates the contact ID.
   * Generally used only during construction, as IDs are usually immutable
   * in the Service layer, but the object itself supports updates if needed.
   *
   * @param contactId the new unique ID
   * @throws IllegalArgumentException if null or longer than allowed length
   */
  protected void updateContactId(String contactId) {
    if (contactId == null) {
      throw new IllegalArgumentException("Contact ID cannot be empty");
    } else if (contactId.length() > CONTACT_ID_LENGTH) {
      throw new IllegalArgumentException("Contact ID cannot be longer than " +
                                         CONTACT_ID_LENGTH + " characters");
    } else {
      this.contactId = contactId;
    }
  }
}
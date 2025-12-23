/*
 * Artifact Two - ContactNotFoundException.java
 * Tyler Eaker
 * SNHU CS-499
 * December 2025
 */

/**
 * Custom checked exception that is thrown when a contact lookup fails.
 * <p>
 * This ensures that service consumers explicitly handle the case where
 * an operation is attempted on a non-existent contact ID.
 * </p>
 */
public class ContactNotFoundException extends Exception {

  /**
   * Creates a new exception instance for the given missing ID.
   *
   * @param id the contact ID that could not be found
   */
  public ContactNotFoundException(String id) {
    super("Contact with ID '" + id + "' does not exist.");
  }
}
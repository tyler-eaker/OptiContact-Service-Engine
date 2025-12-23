/*
 * Artifact Two - ContactConfig.java
 * Tyler Eaker
 * SNHU CS-499
 * December 2025
 */

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Central configuration class for contact field constraints.
 * <p>
 * The values are initialized dynamically from an optional `contact.properties`
 * file on the classpath. If that file is not present or a value is missing,
 * sensible defaults are used (e.g., 10 chars for IDs, 30 for address).
 * </p>
 * <p>
 * Example `contact.properties` content:
 * <pre>
 * contact.id.length=10
 * contact.firstName.length=10
 * contact.lastName.length=10
 * contact.phone.length=10
 * contact.address.length=30
 * </pre>
 * </p>
 */
public final class ContactConfig {

  public static final int CONTACT_PHONENUM_LENGTH;
  public static final int CONTACT_ID_LENGTH;
  public static final int CONTACT_FNAME_LENGTH;
  public static final int CONTACT_LNAME_LENGTH;
  public static final int CONTACT_ADDRESS_LENGTH;

  static {
    // 1. Define default values (matching the original hardcoded requirements)
    int phoneLen = 10;
    int idLen = 10;
    int firstLen = 10;
    int lastLen = 10;
    int addrLen = 30;

    // 2. Attempt to load overrides from contact.properties
    Properties props = new Properties();
    try (InputStream in =
             ContactConfig.class.getResourceAsStream("/contact.properties")) {
      if (in != null) {
        props.load(in);
        // Parse property values, falling back to defaults if parsing fails
        phoneLen = parseOrDefault(props.getProperty("contact.phone.length"),
                                  phoneLen);
        idLen = parseOrDefault(props.getProperty("contact.id.length"), idLen);
        firstLen =
            parseOrDefault(props.getProperty("contact.firstName.length"),
                           firstLen);
        lastLen =
            parseOrDefault(props.getProperty("contact.lastName.length"),
                           lastLen);
        addrLen =
            parseOrDefault(props.getProperty("contact.address.length"),
                           addrLen);
      }
    } catch (IOException e) {
      // If file IO fails, we simply fall back to the hardcoded defaults.
      // In a larger application, logging this exception would be recommended.
    }

    // 3. Assign final static constants
    CONTACT_PHONENUM_LENGTH = phoneLen;
    CONTACT_ID_LENGTH = idLen;
    CONTACT_FNAME_LENGTH = firstLen;
    CONTACT_LNAME_LENGTH = lastLen;
    CONTACT_ADDRESS_LENGTH = addrLen;
  }

  /**
   * Private constructor to prevent instantiation of this utility class.
   */
  private ContactConfig() {
    // Utility class
  }

  /**
   * Helper to parse an integer property safely.
   *
   * @param raw the string value from the properties file
   * @param defaultValue the value to return if raw is null or invalid
   * @return the parsed integer or the default
   */
  private static int parseOrDefault(String raw, int defaultValue) {
    if (raw == null) {
      return defaultValue;
    }
    try {
      return Integer.parseInt(raw.trim());
    } catch (NumberFormatException ex) {
      // Invalid numeric format in properties file; use default.
      return defaultValue;
    }
  }
}
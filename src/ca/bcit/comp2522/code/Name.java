package ca.bcit.comp2522.code;

/**
 * Represents a person's name with first and last components.
 *
 * @author Ziad Malik
 * @version 1.0
 */
public class Name implements Printable
{
    private static final int MAX_NAME_LENGTH = 50;

    private final String first;
    private final String last;

    /**
     * Constructs a Name with the specified first and last names.
     *
     * @param first the first name (must not be null, not blank, less than 50 characters)
     * @param last the last name (must not be null, not blank, less than 50 characters)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Name(final String first,
                final String last)
    {
        validateNamePart(first, "First");
        validateNamePart(last, "Last");

        this.first = first;
        this.last = last;
    }

    /**
     * Returns the first name.
     *
     * @return the first name
     */
    public String getFirst()
    {
        return first;
    }

    /**
     * Returns the last name.
     *
     * @return the last name
     */
    public String getLast()
    {
        return last;
    }

    /**
     * Returns the full name.
     *
     * @return the full name (first and last)
     */
    public String getFullName()
    {
        return first + " " + last;
    }

    /**
     * Prints the full name.
     */
    @Override
    public void display()
    {
        System.out.println("The full name is " + getFullName() + ".");
    }

    /**
     * Validates a name part (first or last).
     *
     * @param namePart the name part to validate
     * @param partType the type of name part for error messages
     * @throws IllegalArgumentException if the name part is invalid
     */
    private static void validateNamePart(final String namePart,
                                         final String partType)
    {
        if (namePart == null || namePart.isBlank())
        {
            throw new IllegalArgumentException(partType + " name must not be null or blank.");
        }

        if (namePart.length() >= MAX_NAME_LENGTH)
        {
            throw new IllegalArgumentException(partType + " name must be less than " + MAX_NAME_LENGTH + " characters.");
        }
    }
}
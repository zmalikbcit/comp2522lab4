package ca.bcit.comp2522.code;

import java.util.Objects;

/**
 * Represents a biography book about a specific person.
 * Two biographies are equal if they are about the same subject.
 *
 * @author Ziad Malik
 * @version 1.0
 */
public class Biography extends Book
{
    private final Person subject;

    /**
     * Constructs a Biography with the specified attributes.
     *
     * @param title the book's title (must not be null, not blank, less than 100 characters)
     * @param yearPublished the year published (must be valid according to Date class constraints)
     * @param author the book's author (must not be null)
     * @param subject the person the biography is about (must not be null)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Biography(final String title,
                     final int yearPublished,
                     final Author author,
                     final Person subject)
    {
        super(title, yearPublished, author);
        validateSubject(subject);

        this.subject = subject;
    }

    /**
     * Returns the subject of this biography.
     *
     * @return the subject
     */
    public Person getSubject()
    {
        return subject;
    }

    /**
     * Prints all attributes of this biography including the subject.
     */
    @Override
    public void display()
    {
        System.out.println("The biography titled " + getTitle() + " was published in " +
                getYearPublished() + " by " + getAuthor().getName().getFullName() +
                " and is about " + subject.getName().getFullName() + ".");
    }

    /**
     * Determines if this biography is equal to another object.
     * Two biographies are equal if they are about the same subject.
     *
     * @param obj the object to compare with
     * @return true if the biographies are about the same subject, false otherwise
     */
    @Override
    public boolean equals(final Object obj)
    {
        final Biography other;

        if (this == obj)
        {
            return true;
        }

        if (obj == null || getClass() != obj.getClass())
        {
            return false;
        }

        other = (Biography) obj;

        return Objects.equals(subject.getName().getFullName(), other.subject.getName().getFullName());
    }

    /**
     * Returns a hash code value for this biography.
     *
     * @return a hash code value
     */
    @Override
    public int hashCode()
    {
        return Objects.hash(subject.getName().getFullName());
    }

    /**
     * Validates that the subject is not null.
     *
     * @param subject the subject to validate
     * @throws IllegalArgumentException if subject is null
     */
    private static void validateSubject(final Person subject)
    {
        if (subject == null)
        {
            throw new IllegalArgumentException("Subject must not be null.");
        }
    }
}
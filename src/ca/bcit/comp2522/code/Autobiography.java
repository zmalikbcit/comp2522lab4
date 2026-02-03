package ca.bcit.comp2522.code;

/**
 * Represents an autobiography where the author writes about themselves.
 * The subject is automatically set to the author.
 *
 * @author Ziad Malik
 * @version 1.0
 */
public class Autobiography extends Biography
{
    /**
     * Constructs an Autobiography with the specified attributes.
     * The subject is automatically set to the author.
     *
     * @param title the book's title (must not be null, not blank, less than 100 characters)
     * @param yearPublished the year published (must be valid according to Date class constraints)
     * @param author the book's author (must not be null)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Autobiography(final String title,
                         final int yearPublished,
                         final Author author)
    {
        super(title, yearPublished, author, author);
    }

    /**
     * Prints all attributes of this autobiography.
     */
    @Override
    public void display()
    {
        System.out.println("The autobiography titled " + getTitle() + " was published in " +
                getYearPublished() + " and was written by " + getAuthor().getName().getFullName() +
                " about themselves.");
    }
}
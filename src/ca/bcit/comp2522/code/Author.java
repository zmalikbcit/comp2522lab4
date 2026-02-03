package ca.bcit.comp2522.code;

/**
 * Represents an author with a specific genre.
 * Inherits all properties and methods from Person.
 *
 * @author Ziad Malik
 * @version 1.0
 */
public class Author extends Person
{
    private static final int MAX_GENRE_LENGTH = 30;

    private final String genre;

    /**
     * Constructs an Author with the specified attributes.
     *
     * @param name the author's name (must not be null)
     * @param dateOfBirth the author's date of birth (must not be null)
     * @param dateOfDeath the author's date of death (nullable for living authors)
     * @param genre the author's genre (must not be null, not blank, less than 30 characters)
     * @throws IllegalArgumentException if any required parameter is invalid
     */
    public Author(final Name name,
                  final Date dateOfBirth,
                  final Date dateOfDeath,
                  final String genre)
    {
        super(name, dateOfBirth, dateOfDeath);
        validateGenre(genre);

        this.genre = genre;
    }

    /**
     * Returns the author's genre.
     *
     * @return the genre
     */
    public String getGenre()
    {
        return genre;
    }

    /**
     * Prints all attributes of this author including genre.
     */
    @Override
    public void display()
    {
        if (getDateOfDeath() == null)
        {
            System.out.println("This author's name is " + getName().getFullName() +
                    ", born on " + getDateOfBirth() + ", is currently living, and writes " + genre + ".");
        }
        else
        {
            System.out.println("This author's name is " + getName().getFullName() +
                    ", born on " + getDateOfBirth() + ", died on " + getDateOfDeath() +
                    ", and wrote " + genre + ".");
        }
    }

    /**
     * Validates that the genre is not null, not blank, and less than the maximum length.
     *
     * @param genre the genre to validate
     * @throws IllegalArgumentException if genre is invalid
     */
    private static void validateGenre(final String genre)
    {
        if (genre == null || genre.isBlank())
        {
            throw new IllegalArgumentException("Genre must not be null or blank.");
        }

        if (genre.length() >= MAX_GENRE_LENGTH)
        {
            throw new IllegalArgumentException("Genre must be less than " + MAX_GENRE_LENGTH + " characters.");
        }
    }
}
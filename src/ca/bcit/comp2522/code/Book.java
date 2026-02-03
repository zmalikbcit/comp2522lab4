package ca.bcit.comp2522.code;

/**
 * Represents a book with a title, publication year, and author.
 * Older books are considered "larger" when compared.
 *
 * @author Ziad Malik
 * @version 1.0
 */
public class Book implements Comparable<Book>, Printable, Reversible
{
    private static final int MAX_TITLE_LENGTH = 100;

    private final String title;
    private final int yearPublished;
    private final Author author;

    /**
     * Constructs a Book with the specified attributes.
     *
     * @param title the book's title (must not be null, not blank, less than 100 characters)
     * @param yearPublished the year published (must be valid according to Date class constraints)
     * @param author the book's author (must not be null)
     * @throws IllegalArgumentException if any parameter is invalid
     */
    public Book(final String title,
                final int yearPublished,
                final Author author)
    {
        validateTitle(title);
        validateAuthor(author);

        this.title = title;
        this.yearPublished = yearPublished;
        this.author = author;
    }

    /**
     * Returns the book's title.
     *
     * @return the title
     */
    public String getTitle()
    {
        return title;
    }

    /**
     * Returns the year the book was published.
     *
     * @return the year published
     */
    public int getYearPublished()
    {
        return yearPublished;
    }

    /**
     * Returns the book's author.
     *
     * @return the author
     */
    public Author getAuthor()
    {
        return author;
    }

    /**
     * Compares this book to another book by publication year.
     * Older books are considered "larger".
     *
     * @param other the other book to compare to
     * @return a negative integer if this book is newer, zero if same year, positive if older
     */
    @Override
    public int compareTo(final Book other)
    {
        if (this.yearPublished < other.yearPublished)
        {
            return 1;
        }
        else if (this.yearPublished > other.yearPublished)
        {
            return -1;
        }

        return 0;
    }

    /**
     * Prints all attributes of this book.
     */
    @Override
    public void display()
    {
        System.out.println("The book titled " + title + " was published in " +
                yearPublished + " by " + author.getName().getFullName() + ".");
    }

    /**
     * Prints the book title backward.
     */
    @Override
    public void backward()
    {
        final StringBuilder reversed;

        reversed = new StringBuilder(title);
        reversed.reverse();

        System.out.println("The title backward is: " + reversed);
    }

    /**
     * Validates that the title is not null, not blank, and less than the maximum length.
     *
     * @param title the title to validate
     * @throws IllegalArgumentException if title is invalid
     */
    private static void validateTitle(final String title)
    {
        if (title == null || title.isBlank())
        {
            throw new IllegalArgumentException("Title must not be null or blank.");
        }

        if (title.length() >= MAX_TITLE_LENGTH)
        {
            throw new IllegalArgumentException("Title must be less than " + MAX_TITLE_LENGTH + " characters.");
        }
    }

    /**
     * Validates that the author is not null.
     *
     * @param author the author to validate
     * @throws IllegalArgumentException if author is null
     */
    private static void validateAuthor(final Author author)
    {
        if (author == null)
        {
            throw new IllegalArgumentException("Author must not be null.");
        }
    }
}
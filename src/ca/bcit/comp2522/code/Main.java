package ca.bcit.comp2522.code;

/**
 * Main test driver for the bookstore system.
 * Creates and tests books, biographies, and autobiographies.
 *
 * @author Your Name
 * @version 1.0
 */
public class Main
{
    // Book data constants
    private static final String BOOK1_TITLE = "1984";
    private static final int BOOK1_YEAR = 1949;
    private static final String BOOK1_AUTHOR_FIRST = "George";
    private static final String BOOK1_AUTHOR_LAST = "Orwell";
    private static final int BOOK1_AUTHOR_BIRTH_YEAR = 1903;
    private static final int BOOK1_AUTHOR_BIRTH_MONTH = 6;
    private static final int BOOK1_AUTHOR_BIRTH_DAY = 25;
    private static final int BOOK1_AUTHOR_DEATH_YEAR = 1950;
    private static final int BOOK1_AUTHOR_DEATH_MONTH = 1;
    private static final int BOOK1_AUTHOR_DEATH_DAY = 21;

    private static final String BOOK2_TITLE = "To Kill a Mockingbird";
    private static final int BOOK2_YEAR = 1960;
    private static final String BOOK2_AUTHOR_FIRST = "Harper";
    private static final String BOOK2_AUTHOR_LAST = "Lee";
    private static final int BOOK2_AUTHOR_BIRTH_YEAR = 1926;
    private static final int BOOK2_AUTHOR_BIRTH_MONTH = 4;
    private static final int BOOK2_AUTHOR_BIRTH_DAY = 28;
    private static final int BOOK2_AUTHOR_DEATH_YEAR = 2016;
    private static final int BOOK2_AUTHOR_DEATH_MONTH = 2;
    private static final int BOOK2_AUTHOR_DEATH_DAY = 19;

    private static final String BOOK3_TITLE = "Wuthering Heights";
    private static final int BOOK3_YEAR = 1847;
    private static final String BOOK3_AUTHOR_FIRST = "Emily";
    private static final String BOOK3_AUTHOR_LAST = "Bronte";
    private static final int BOOK3_AUTHOR_BIRTH_YEAR = 1818;
    private static final int BOOK3_AUTHOR_BIRTH_MONTH = 7;
    private static final int BOOK3_AUTHOR_BIRTH_DAY = 30;
    private static final int BOOK3_AUTHOR_DEATH_YEAR = 1848;
    private static final int BOOK3_AUTHOR_DEATH_MONTH = 12;
    private static final int BOOK3_AUTHOR_DEATH_DAY = 19;

    private static final String BOOK4_TITLE = "The Great Gatsby";
    private static final int BOOK4_YEAR = 1925;
    private static final String BOOK4_AUTHOR_FIRST = "F. Scott";
    private static final String BOOK4_AUTHOR_LAST = "Fitzgerald";
    private static final int BOOK4_AUTHOR_BIRTH_YEAR = 1896;
    private static final int BOOK4_AUTHOR_BIRTH_MONTH = 9;
    private static final int BOOK4_AUTHOR_BIRTH_DAY = 24;
    private static final int BOOK4_AUTHOR_DEATH_YEAR = 1940;
    private static final int BOOK4_AUTHOR_DEATH_MONTH = 12;
    private static final int BOOK4_AUTHOR_DEATH_DAY = 21;

    private static final String BOOK5_TITLE = "Moby-Dick";
    private static final int BOOK5_YEAR = 1851;
    private static final String BOOK5_AUTHOR_FIRST = "Herman";
    private static final String BOOK5_AUTHOR_LAST = "Melville";
    private static final int BOOK5_AUTHOR_BIRTH_YEAR = 1819;
    private static final int BOOK5_AUTHOR_BIRTH_MONTH = 8;
    private static final int BOOK5_AUTHOR_BIRTH_DAY = 1;
    private static final int BOOK5_AUTHOR_DEATH_YEAR = 1891;
    private static final int BOOK5_AUTHOR_DEATH_MONTH = 9;
    private static final int BOOK5_AUTHOR_DEATH_DAY = 28;

    // Biography data constants
    private static final String BIO1_TITLE = "The Power Broker";
    private static final int BIO1_YEAR = 1974;
    private static final String BIO1_AUTHOR_FIRST = "Robert";
    private static final String BIO1_AUTHOR_LAST = "Caro";
    private static final String BIO1_SUBJECT_FIRST = "Robert";
    private static final String BIO1_SUBJECT_LAST = "Moses";

    private static final String BIO2_TITLE = "Steve Jobs";
    private static final int BIO2_YEAR = 2011;
    private static final String BIO2_AUTHOR_FIRST = "Walter";
    private static final String BIO2_AUTHOR_LAST = "Isaacson";
    private static final String BIO2_SUBJECT_FIRST = "Steve";
    private static final String BIO2_SUBJECT_LAST = "Jobs";

    private static final String BIO3_TITLE = "Churchill: A Life";
    private static final int BIO3_YEAR = 1991;
    private static final String BIO3_AUTHOR_FIRST = "Martin";
    private static final String BIO3_AUTHOR_LAST = "Gilbert";
    private static final String BIO3_SUBJECT_FIRST = "Winston";
    private static final String BIO3_SUBJECT_LAST = "Churchill";

    private static final String BIO4_TITLE = "Alexander Hamilton";
    private static final int BIO4_YEAR = 2004;
    private static final String BIO4_AUTHOR_FIRST = "Ron";
    private static final String BIO4_AUTHOR_LAST = "Chernow";
    private static final String BIO4_SUBJECT_FIRST = "Alexander";
    private static final String BIO4_SUBJECT_LAST = "Hamilton";

    private static final String BIO5_TITLE = "Einstein: His Life and Universe";
    private static final int BIO5_YEAR = 2007;
    private static final String BIO5_SUBJECT_FIRST = "Albert";
    private static final String BIO5_SUBJECT_LAST = "Einstein";

    // Autobiography data constants
    private static final String AUTO1_TITLE = "The Diary of a Young Girl";
    private static final int AUTO1_YEAR = 1947;
    private static final String AUTO1_AUTHOR_FIRST = "Anne";
    private static final String AUTO1_AUTHOR_LAST = "Frank";
    private static final int AUTO1_AUTHOR_BIRTH_YEAR = 1929;
    private static final int AUTO1_AUTHOR_BIRTH_MONTH = 6;
    private static final int AUTO1_AUTHOR_BIRTH_DAY = 12;
    private static final int AUTO1_AUTHOR_DEATH_YEAR = 1945;
    private static final int AUTO1_AUTHOR_DEATH_MONTH = 2;
    private static final int AUTO1_AUTHOR_DEATH_DAY = 28;

    private static final String AUTO2_TITLE = "Long Walk to Freedom";
    private static final int AUTO2_YEAR = 1994;
    private static final String AUTO2_AUTHOR_FIRST = "Nelson";
    private static final String AUTO2_AUTHOR_LAST = "Mandela";
    private static final int AUTO2_AUTHOR_BIRTH_YEAR = 1918;
    private static final int AUTO2_AUTHOR_BIRTH_MONTH = 7;
    private static final int AUTO2_AUTHOR_BIRTH_DAY = 18;
    private static final int AUTO2_AUTHOR_DEATH_YEAR = 2013;
    private static final int AUTO2_AUTHOR_DEATH_MONTH = 12;
    private static final int AUTO2_AUTHOR_DEATH_DAY = 5;

    private static final String AUTO3_TITLE = "The Story of My Experiments with Truth";
    private static final int AUTO3_YEAR = 1927;
    private static final String AUTO3_AUTHOR_FIRST = "Mahatma";
    private static final String AUTO3_AUTHOR_LAST = "Gandhi";
    private static final int AUTO3_AUTHOR_BIRTH_YEAR = 1869;
    private static final int AUTO3_AUTHOR_BIRTH_MONTH = 10;
    private static final int AUTO3_AUTHOR_BIRTH_DAY = 2;
    private static final int AUTO3_AUTHOR_DEATH_YEAR = 1948;
    private static final int AUTO3_AUTHOR_DEATH_MONTH = 1;
    private static final int AUTO3_AUTHOR_DEATH_DAY = 30;

    private static final String AUTO4_TITLE = "I Know Why the Caged Bird Sings";
    private static final int AUTO4_YEAR = 1969;
    private static final String AUTO4_AUTHOR_FIRST = "Maya";
    private static final String AUTO4_AUTHOR_LAST = "Angelou";
    private static final int AUTO4_AUTHOR_BIRTH_YEAR = 1928;
    private static final int AUTO4_AUTHOR_BIRTH_MONTH = 4;
    private static final int AUTO4_AUTHOR_BIRTH_DAY = 4;
    private static final int AUTO4_AUTHOR_DEATH_YEAR = 2014;
    private static final int AUTO4_AUTHOR_DEATH_MONTH = 5;
    private static final int AUTO4_AUTHOR_DEATH_DAY = 28;

    private static final String AUTO5_TITLE = "Autobiography of Malcolm X";
    private static final int AUTO5_YEAR = 1965;
    private static final String AUTO5_AUTHOR_FIRST = "Malcolm";
    private static final String AUTO5_AUTHOR_LAST = "X";
    private static final int AUTO5_AUTHOR_BIRTH_YEAR = 1925;
    private static final int AUTO5_AUTHOR_BIRTH_MONTH = 5;
    private static final int AUTO5_AUTHOR_BIRTH_DAY = 19;
    private static final int AUTO5_AUTHOR_DEATH_YEAR = 1965;
    private static final int AUTO5_AUTHOR_DEATH_MONTH = 2;
    private static final int AUTO5_AUTHOR_DEATH_DAY = 21;

    // Generic constants for simplicity
    private static final int BIRTH_YEAR = 1950;
    private static final int BIRTH_MONTH = 1;
    private static final int BIRTH_DAY = 1;
    private static final String FICTION_GENRE = "Fiction";
    private static final String BIOGRAPHY_GENRE = "Biography";

    /**
     * Program entry point.
     * Creates books, biographies, and autobiographies, then performs comparisons and displays.
     *
     * @param args command line arguments (not used)
     */
    public static void main(final String[] args)
    {
        final Book book1;
        final Book book2;
        final Book book3;
        final Book book4;
        final Book book5;

        final Biography bio1;
        final Biography bio2;
        final Biography bio3;
        final Biography bio4;
        final Biography bio5;

        final Autobiography auto1;
        final Autobiography auto2;
        final Autobiography auto3;
        final Autobiography auto4;
        final Autobiography auto5;

        // Create books
        book1 = createBook(BOOK1_TITLE, BOOK1_YEAR, BOOK1_AUTHOR_FIRST, BOOK1_AUTHOR_LAST,
                BOOK1_AUTHOR_BIRTH_YEAR, BOOK1_AUTHOR_BIRTH_MONTH, BOOK1_AUTHOR_BIRTH_DAY,
                BOOK1_AUTHOR_DEATH_YEAR, BOOK1_AUTHOR_DEATH_MONTH, BOOK1_AUTHOR_DEATH_DAY, FICTION_GENRE);
        book2 = createBook(BOOK2_TITLE, BOOK2_YEAR, BOOK2_AUTHOR_FIRST, BOOK2_AUTHOR_LAST,
                BOOK2_AUTHOR_BIRTH_YEAR, BOOK2_AUTHOR_BIRTH_MONTH, BOOK2_AUTHOR_BIRTH_DAY,
                BOOK2_AUTHOR_DEATH_YEAR, BOOK2_AUTHOR_DEATH_MONTH, BOOK2_AUTHOR_DEATH_DAY, FICTION_GENRE);
        book3 = createBook(BOOK3_TITLE, BOOK3_YEAR, BOOK3_AUTHOR_FIRST, BOOK3_AUTHOR_LAST,
                BOOK3_AUTHOR_BIRTH_YEAR, BOOK3_AUTHOR_BIRTH_MONTH, BOOK3_AUTHOR_BIRTH_DAY,
                BOOK3_AUTHOR_DEATH_YEAR, BOOK3_AUTHOR_DEATH_MONTH, BOOK3_AUTHOR_DEATH_DAY, FICTION_GENRE);
        book4 = createBook(BOOK4_TITLE, BOOK4_YEAR, BOOK4_AUTHOR_FIRST, BOOK4_AUTHOR_LAST,
                BOOK4_AUTHOR_BIRTH_YEAR, BOOK4_AUTHOR_BIRTH_MONTH, BOOK4_AUTHOR_BIRTH_DAY,
                BOOK4_AUTHOR_DEATH_YEAR, BOOK4_AUTHOR_DEATH_MONTH, BOOK4_AUTHOR_DEATH_DAY, FICTION_GENRE);
        book5 = createBook(BOOK5_TITLE, BOOK5_YEAR, BOOK5_AUTHOR_FIRST, BOOK5_AUTHOR_LAST,
                BOOK5_AUTHOR_BIRTH_YEAR, BOOK5_AUTHOR_BIRTH_MONTH, BOOK5_AUTHOR_BIRTH_DAY,
                BOOK5_AUTHOR_DEATH_YEAR, BOOK5_AUTHOR_DEATH_MONTH, BOOK5_AUTHOR_DEATH_DAY, FICTION_GENRE);

        // Create biographies
        bio1 = createBiography(BIO1_TITLE, BIO1_YEAR, BIO1_AUTHOR_FIRST, BIO1_AUTHOR_LAST,
                BIO1_SUBJECT_FIRST, BIO1_SUBJECT_LAST);
        bio2 = createBiography(BIO2_TITLE, BIO2_YEAR, BIO2_AUTHOR_FIRST, BIO2_AUTHOR_LAST,
                BIO2_SUBJECT_FIRST, BIO2_SUBJECT_LAST);
        bio3 = createBiography(BIO3_TITLE, BIO3_YEAR, BIO3_AUTHOR_FIRST, BIO3_AUTHOR_LAST,
                BIO3_SUBJECT_FIRST, BIO3_SUBJECT_LAST);
        bio4 = createBiography(BIO4_TITLE, BIO4_YEAR, BIO4_AUTHOR_FIRST, BIO4_AUTHOR_LAST,
                BIO4_SUBJECT_FIRST, BIO4_SUBJECT_LAST);
        bio5 = createBiography(BIO5_TITLE, BIO5_YEAR, BIO2_AUTHOR_FIRST, BIO2_AUTHOR_LAST,
                BIO5_SUBJECT_FIRST, BIO5_SUBJECT_LAST);

        // Create autobiographies
        auto1 = createAutobiography(AUTO1_TITLE, AUTO1_YEAR, AUTO1_AUTHOR_FIRST, AUTO1_AUTHOR_LAST,
                AUTO1_AUTHOR_BIRTH_YEAR, AUTO1_AUTHOR_BIRTH_MONTH, AUTO1_AUTHOR_BIRTH_DAY,
                AUTO1_AUTHOR_DEATH_YEAR, AUTO1_AUTHOR_DEATH_MONTH, AUTO1_AUTHOR_DEATH_DAY);
        auto2 = createAutobiography(AUTO2_TITLE, AUTO2_YEAR, AUTO2_AUTHOR_FIRST, AUTO2_AUTHOR_LAST,
                AUTO2_AUTHOR_BIRTH_YEAR, AUTO2_AUTHOR_BIRTH_MONTH, AUTO2_AUTHOR_BIRTH_DAY,
                AUTO2_AUTHOR_DEATH_YEAR, AUTO2_AUTHOR_DEATH_MONTH, AUTO2_AUTHOR_DEATH_DAY);
        auto3 = createAutobiography(AUTO3_TITLE, AUTO3_YEAR, AUTO3_AUTHOR_FIRST, AUTO3_AUTHOR_LAST,
                AUTO3_AUTHOR_BIRTH_YEAR, AUTO3_AUTHOR_BIRTH_MONTH, AUTO3_AUTHOR_BIRTH_DAY,
                AUTO3_AUTHOR_DEATH_YEAR, AUTO3_AUTHOR_DEATH_MONTH, AUTO3_AUTHOR_DEATH_DAY);
        auto4 = createAutobiography(AUTO4_TITLE, AUTO4_YEAR, AUTO4_AUTHOR_FIRST, AUTO4_AUTHOR_LAST,
                AUTO4_AUTHOR_BIRTH_YEAR, AUTO4_AUTHOR_BIRTH_MONTH, AUTO4_AUTHOR_BIRTH_DAY,
                AUTO4_AUTHOR_DEATH_YEAR, AUTO4_AUTHOR_DEATH_MONTH, AUTO4_AUTHOR_DEATH_DAY);
        auto5 = createAutobiography(AUTO5_TITLE, AUTO5_YEAR, AUTO5_AUTHOR_FIRST, AUTO5_AUTHOR_LAST,
                AUTO5_AUTHOR_BIRTH_YEAR, AUTO5_AUTHOR_BIRTH_MONTH, AUTO5_AUTHOR_BIRTH_DAY,
                AUTO5_AUTHOR_DEATH_YEAR, AUTO5_AUTHOR_DEATH_MONTH, AUTO5_AUTHOR_DEATH_DAY);

        // Display all books
        System.out.println("=== BOOKS ===");
        book1.display();
        book2.display();
        book3.display();
        book4.display();
        book5.display();

        System.out.println("\n=== BIOGRAPHIES ===");
        bio1.display();
        bio2.display();
        bio3.display();
        bio4.display();
        bio5.display();

        System.out.println("\n=== AUTOBIOGRAPHIES ===");
        auto1.display();
        auto2.display();
        auto3.display();
        auto4.display();
        auto5.display();

        // Demonstrate Reversible interface
        System.out.println("\n=== BACKWARD TITLES ===");
        book1.backward();
        book3.backward();
        bio2.backward();

        System.out.println("\n=== BACKWARD NAMES ===");
        book1.getAuthor().backward();
        auto1.getAuthor().backward();

        // Demonstrate comparisons using compareTo and equals
        System.out.println("\n=== BOOK COMPARISONS (by publication year - older is larger) ===");
        printBookComparison(book1, book2);
        printBookComparison(book3, book5);

        System.out.println("\n=== AUTHOR COMPARISONS (by birth date - older is larger) ===");
        printAuthorComparison(book1.getAuthor(), book2.getAuthor());
        printAuthorComparison(book3.getAuthor(), book4.getAuthor());

        System.out.println("\n=== BIOGRAPHY EQUALITY (by subject) ===");
        printBiographyEquality(bio1, bio2);
        printBiographyEquality(bio3, bio4);
    }

    /**
     * Creates a Book with the specified details.
     *
     * @param title the book title
     * @param yearPublished the year published
     * @param authorFirst the author's first name
     * @param authorLast the author's last name
     * @param birthYear the author's birth year
     * @param birthMonth the author's birth month
     * @param birthDay the author's birth day
     * @param deathYear the author's death year
     * @param deathMonth the author's death month
     * @param deathDay the author's death day
     * @param genre the author's genre
     * @return the created Book
     */
    private static Book createBook(final String title,
                                   final int yearPublished,
                                   final String authorFirst,
                                   final String authorLast,
                                   final int birthYear,
                                   final int birthMonth,
                                   final int birthDay,
                                   final int deathYear,
                                   final int deathMonth,
                                   final int deathDay,
                                   final String genre)
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(authorFirst, authorLast);
        birthDate = new Date(birthYear, birthMonth, birthDay);
        deathDate = new Date(deathYear, deathMonth, deathDay);
        author = new Author(authorName, birthDate, deathDate, genre);

        return new Book(title, yearPublished, author);
    }

    /**
     * Creates a Biography with the specified details.
     *
     * @param title the biography title
     * @param yearPublished the year published
     * @param authorFirst the author's first name
     * @param authorLast the author's last name
     * @param subjectFirst the subject's first name
     * @param subjectLast the subject's last name
     * @return the created Biography
     */
    private static Biography createBiography(final String title,
                                             final int yearPublished,
                                             final String authorFirst,
                                             final String authorLast,
                                             final String subjectFirst,
                                             final String subjectLast)
    {
        final Name authorName;
        final Date authorBirthDate;
        final Author author;
        final Name subjectName;
        final Date subjectBirthDate;
        final Person subject;

        authorName = new Name(authorFirst, authorLast);
        authorBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        author = new Author(authorName, authorBirthDate, null, BIOGRAPHY_GENRE);

        subjectName = new Name(subjectFirst, subjectLast);
        subjectBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        subject = new Person(subjectName, subjectBirthDate, null);

        return new Biography(title, yearPublished, author, subject);
    }

    /**
     * Creates an Autobiography with the specified details.
     *
     * @param title the autobiography title
     * @param yearPublished the year published
     * @param authorFirst the author's first name
     * @param authorLast the author's last name
     * @param birthYear the author's birth year
     * @param birthMonth the author's birth month
     * @param birthDay the author's birth day
     * @param deathYear the author's death year
     * @param deathMonth the author's death month
     * @param deathDay the author's death day
     * @return the created Autobiography
     */
    private static Autobiography createAutobiography(final String title,
                                                     final int yearPublished,
                                                     final String authorFirst,
                                                     final String authorLast,
                                                     final int birthYear,
                                                     final int birthMonth,
                                                     final int birthDay,
                                                     final int deathYear,
                                                     final int deathMonth,
                                                     final int deathDay)
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(authorFirst, authorLast);
        birthDate = new Date(birthYear, birthMonth, birthDay);
        deathDate = new Date(deathYear, deathMonth, deathDay);
        author = new Author(authorName, birthDate, deathDate, BIOGRAPHY_GENRE);

        return new Autobiography(title, yearPublished, author);
    }

    /**
     * Prints the comparison result between two books using compareTo.
     *
     * @param book1 the first book
     * @param book2 the second book
     */
    private static void printBookComparison(final Book book1,
                                            final Book book2)
    {
        if (book1.compareTo(book2) > 0)
        {
            System.out.println(book1.getTitle() + " (" + book1.getYearPublished() +
                    ") is older than " + book2.getTitle() + " (" + book2.getYearPublished() + ").");
        }
        else if (book1.compareTo(book2) < 0)
        {
            System.out.println(book1.getTitle() + " (" + book1.getYearPublished() +
                    ") is newer than " + book2.getTitle() + " (" + book2.getYearPublished() + ").");
        }
        else
        {
            System.out.println(book1.getTitle() + " and " + book2.getTitle() +
                    " were published in the same year.");
        }
    }

    /**
     * Prints the comparison result between two authors using compareTo.
     *
     * @param author1 the first author
     * @param author2 the second author
     */
    private static void printAuthorComparison(final Author author1,
                                              final Author author2)
    {
        if (author1.compareTo(author2) > 0)
        {
            System.out.println(author1.getName().getFullName() +
                    " is older than " + author2.getName().getFullName() + ".");
        }
        else if (author1.compareTo(author2) < 0)
        {
            System.out.println(author1.getName().getFullName() +
                    " is younger than " + author2.getName().getFullName() + ".");
        }
        else
        {
            System.out.println(author1.getName().getFullName() + " and " +
                    author2.getName().getFullName() + " were born on the same date.");
        }
    }

    /**
     * Prints the equality result between two biographies using equals.
     *
     * @param bio1 the first biography
     * @param bio2 the second biography
     */
    private static void printBiographyEquality(final Biography bio1,
                                               final Biography bio2)
    {
        if (bio1.equals(bio2))
        {
            System.out.println(bio1.getTitle() + " and " + bio2.getTitle() +
                    " are about the same subject.");
        }
        else
        {
            System.out.println(bio1.getTitle() + " and " + bio2.getTitle() +
                    " are about different subjects.");
        }
    }
}
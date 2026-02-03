package ca.bcit.comp2522.code;

/**
 * Main test driver for the bookstore system.
 * Creates and tests books, biographies, and autobiographies.
 *
 * @author Ziad Malik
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
        book1 = createBook1();
        book2 = createBook2();
        book3 = createBook3();
        book4 = createBook4();
        book5 = createBook5();

        // Create biographies
        bio1 = createBio1();
        bio2 = createBio2();
        bio3 = createBio3();
        bio4 = createBio4();
        bio5 = createBio5();

        // Create autobiographies
        auto1 = createAuto1();
        auto2 = createAuto2();
        auto3 = createAuto3();
        auto4 = createAuto4();
        auto5 = createAuto5();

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

        // Demonstrate comparisons
        System.out.println("\n=== BOOK COMPARISONS (by publication year - older is larger) ===");
        compareBooks(book1, book2);
        compareBooks(book3, book5);

        System.out.println("\n=== AUTHOR COMPARISONS (by birth date - older is larger) ===");
        compareAuthors(book1.getAuthor(), book2.getAuthor());
        compareAuthors(book3.getAuthor(), book4.getAuthor());

        System.out.println("\n=== BIOGRAPHY EQUALITY (by subject) ===");
        testBiographyEquality(bio1, bio2);
        testBiographyEquality(bio3, bio4);
    }

    /**
     * Creates the first book: 1984.
     *
     * @return the book object
     */
    private static Book createBook1()
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(BOOK1_AUTHOR_FIRST, BOOK1_AUTHOR_LAST);
        birthDate = new Date(BOOK1_AUTHOR_BIRTH_YEAR, BOOK1_AUTHOR_BIRTH_MONTH, BOOK1_AUTHOR_BIRTH_DAY);
        deathDate = new Date(BOOK1_AUTHOR_DEATH_YEAR, BOOK1_AUTHOR_DEATH_MONTH, BOOK1_AUTHOR_DEATH_DAY);
        author = new Author(authorName, birthDate, deathDate, FICTION_GENRE);

        return new Book(BOOK1_TITLE, BOOK1_YEAR, author);
    }

    /**
     * Creates the second book: To Kill a Mockingbird.
     *
     * @return the book object
     */
    private static Book createBook2()
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(BOOK2_AUTHOR_FIRST, BOOK2_AUTHOR_LAST);
        birthDate = new Date(BOOK2_AUTHOR_BIRTH_YEAR, BOOK2_AUTHOR_BIRTH_MONTH, BOOK2_AUTHOR_BIRTH_DAY);
        deathDate = new Date(BOOK2_AUTHOR_DEATH_YEAR, BOOK2_AUTHOR_DEATH_MONTH, BOOK2_AUTHOR_DEATH_DAY);
        author = new Author(authorName, birthDate, deathDate, FICTION_GENRE);

        return new Book(BOOK2_TITLE, BOOK2_YEAR, author);
    }

    /**
     * Creates the third book: Pride and Prejudice.
     *
     * @return the book object
     */
    private static Book createBook3()
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(BOOK3_AUTHOR_FIRST, BOOK3_AUTHOR_LAST);
        birthDate = new Date(BOOK3_AUTHOR_BIRTH_YEAR, BOOK3_AUTHOR_BIRTH_MONTH, BOOK3_AUTHOR_BIRTH_DAY);
        deathDate = new Date(BOOK3_AUTHOR_DEATH_YEAR, BOOK3_AUTHOR_DEATH_MONTH, BOOK3_AUTHOR_DEATH_DAY);
        author = new Author(authorName, birthDate, deathDate, FICTION_GENRE);

        return new Book(BOOK3_TITLE, BOOK3_YEAR, author);
    }

    /**
     * Creates the fourth book: The Great Gatsby.
     *
     * @return the book object
     */
    private static Book createBook4()
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(BOOK4_AUTHOR_FIRST, BOOK4_AUTHOR_LAST);
        birthDate = new Date(BOOK4_AUTHOR_BIRTH_YEAR, BOOK4_AUTHOR_BIRTH_MONTH, BOOK4_AUTHOR_BIRTH_DAY);
        deathDate = new Date(BOOK4_AUTHOR_DEATH_YEAR, BOOK4_AUTHOR_DEATH_MONTH, BOOK4_AUTHOR_DEATH_DAY);
        author = new Author(authorName, birthDate, deathDate, FICTION_GENRE);

        return new Book(BOOK4_TITLE, BOOK4_YEAR, author);
    }

    /**
     * Creates the fifth book: Moby-Dick.
     *
     * @return the book object
     */
    private static Book createBook5()
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(BOOK5_AUTHOR_FIRST, BOOK5_AUTHOR_LAST);
        birthDate = new Date(BOOK5_AUTHOR_BIRTH_YEAR, BOOK5_AUTHOR_BIRTH_MONTH, BOOK5_AUTHOR_BIRTH_DAY);
        deathDate = new Date(BOOK5_AUTHOR_DEATH_YEAR, BOOK5_AUTHOR_DEATH_MONTH, BOOK5_AUTHOR_DEATH_DAY);
        author = new Author(authorName, birthDate, deathDate, FICTION_GENRE);

        return new Book(BOOK5_TITLE, BOOK5_YEAR, author);
    }

    /**
     * Creates the first biography: The Power Broker.
     *
     * @return the biography object
     */
    private static Biography createBio1()
    {
        final Name authorName;
        final Date authorBirthDate;
        final Author author;
        final Name subjectName;
        final Date subjectBirthDate;
        final Person subject;

        authorName = new Name(BIO1_AUTHOR_FIRST, BIO1_AUTHOR_LAST);
        authorBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        author = new Author(authorName, authorBirthDate, null, BIOGRAPHY_GENRE);

        subjectName = new Name(BIO1_SUBJECT_FIRST, BIO1_SUBJECT_LAST);
        subjectBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        subject = new Person(subjectName, subjectBirthDate, null);

        return new Biography(BIO1_TITLE, BIO1_YEAR, author, subject);
    }

    /**
     * Creates the second biography: Steve Jobs.
     *
     * @return the biography object
     */
    private static Biography createBio2()
    {
        final Name authorName;
        final Date authorBirthDate;
        final Author author;
        final Name subjectName;
        final Date subjectBirthDate;
        final Person subject;

        authorName = new Name(BIO2_AUTHOR_FIRST, BIO2_AUTHOR_LAST);
        authorBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        author = new Author(authorName, authorBirthDate, null, BIOGRAPHY_GENRE);

        subjectName = new Name(BIO2_SUBJECT_FIRST, BIO2_SUBJECT_LAST);
        subjectBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        subject = new Person(subjectName, subjectBirthDate, null);

        return new Biography(BIO2_TITLE, BIO2_YEAR, author, subject);
    }

    /**
     * Creates the third biography: Churchill: A Life.
     *
     * @return the biography object
     */
    private static Biography createBio3()
    {
        final Name authorName;
        final Date authorBirthDate;
        final Author author;
        final Name subjectName;
        final Date subjectBirthDate;
        final Person subject;

        authorName = new Name(BIO3_AUTHOR_FIRST, BIO3_AUTHOR_LAST);
        authorBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        author = new Author(authorName, authorBirthDate, null, BIOGRAPHY_GENRE);

        subjectName = new Name(BIO3_SUBJECT_FIRST, BIO3_SUBJECT_LAST);
        subjectBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        subject = new Person(subjectName, subjectBirthDate, null);

        return new Biography(BIO3_TITLE, BIO3_YEAR, author, subject);
    }

    /**
     * Creates the fourth biography: Alexander Hamilton.
     *
     * @return the biography object
     */
    private static Biography createBio4()
    {
        final Name authorName;
        final Date authorBirthDate;
        final Author author;
        final Name subjectName;
        final Date subjectBirthDate;
        final Person subject;

        authorName = new Name(BIO4_AUTHOR_FIRST, BIO4_AUTHOR_LAST);
        authorBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        author = new Author(authorName, authorBirthDate, null, BIOGRAPHY_GENRE);

        subjectName = new Name(BIO4_SUBJECT_FIRST, BIO4_SUBJECT_LAST);
        subjectBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        subject = new Person(subjectName, subjectBirthDate, null);

        return new Biography(BIO4_TITLE, BIO4_YEAR, author, subject);
    }

    /**
     * Creates the fifth biography: Einstein: His Life and Universe.
     *
     * @return the biography object
     */
    private static Biography createBio5()
    {
        final Name authorName;
        final Date authorBirthDate;
        final Author author;
        final Name subjectName;
        final Date subjectBirthDate;
        final Person subject;

        authorName = new Name(BIO2_AUTHOR_FIRST, BIO2_AUTHOR_LAST);
        authorBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        author = new Author(authorName, authorBirthDate, null, BIOGRAPHY_GENRE);

        subjectName = new Name(BIO5_SUBJECT_FIRST, BIO5_SUBJECT_LAST);
        subjectBirthDate = new Date(BIRTH_YEAR, BIRTH_MONTH, BIRTH_DAY);
        subject = new Person(subjectName, subjectBirthDate, null);

        return new Biography(BIO5_TITLE, BIO5_YEAR, author, subject);
    }

    /**
     * Creates the first autobiography: The Diary of a Young Girl.
     *
     * @return the autobiography object
     */
    private static Autobiography createAuto1()
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(AUTO1_AUTHOR_FIRST, AUTO1_AUTHOR_LAST);
        birthDate = new Date(AUTO1_AUTHOR_BIRTH_YEAR, AUTO1_AUTHOR_BIRTH_MONTH, AUTO1_AUTHOR_BIRTH_DAY);
        deathDate = new Date(AUTO1_AUTHOR_DEATH_YEAR, AUTO1_AUTHOR_DEATH_MONTH, AUTO1_AUTHOR_DEATH_DAY);
        author = new Author(authorName, birthDate, deathDate, BIOGRAPHY_GENRE);

        return new Autobiography(AUTO1_TITLE, AUTO1_YEAR, author);
    }

    /**
     * Creates the second autobiography: Long Walk to Freedom.
     *
     * @return the autobiography object
     */
    private static Autobiography createAuto2()
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(AUTO2_AUTHOR_FIRST, AUTO2_AUTHOR_LAST);
        birthDate = new Date(AUTO2_AUTHOR_BIRTH_YEAR, AUTO2_AUTHOR_BIRTH_MONTH, AUTO2_AUTHOR_BIRTH_DAY);
        deathDate = new Date(AUTO2_AUTHOR_DEATH_YEAR, AUTO2_AUTHOR_DEATH_MONTH, AUTO2_AUTHOR_DEATH_DAY);
        author = new Author(authorName, birthDate, deathDate, BIOGRAPHY_GENRE);

        return new Autobiography(AUTO2_TITLE, AUTO2_YEAR, author);
    }

    /**
     * Creates the third autobiography: The Story of My Experiments with Truth.
     *
     * @return the autobiography object
     */
    private static Autobiography createAuto3()
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(AUTO3_AUTHOR_FIRST, AUTO3_AUTHOR_LAST);
        birthDate = new Date(AUTO3_AUTHOR_BIRTH_YEAR, AUTO3_AUTHOR_BIRTH_MONTH, AUTO3_AUTHOR_BIRTH_DAY);
        deathDate = new Date(AUTO3_AUTHOR_DEATH_YEAR, AUTO3_AUTHOR_DEATH_MONTH, AUTO3_AUTHOR_DEATH_DAY);
        author = new Author(authorName, birthDate, deathDate, BIOGRAPHY_GENRE);

        return new Autobiography(AUTO3_TITLE, AUTO3_YEAR, author);
    }

    /**
     * Creates the fourth autobiography: I Know Why the Caged Bird Sings.
     *
     * @return the autobiography object
     */
    private static Autobiography createAuto4()
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(AUTO4_AUTHOR_FIRST, AUTO4_AUTHOR_LAST);
        birthDate = new Date(AUTO4_AUTHOR_BIRTH_YEAR, AUTO4_AUTHOR_BIRTH_MONTH, AUTO4_AUTHOR_BIRTH_DAY);
        deathDate = new Date(AUTO4_AUTHOR_DEATH_YEAR, AUTO4_AUTHOR_DEATH_MONTH, AUTO4_AUTHOR_DEATH_DAY);
        author = new Author(authorName, birthDate, deathDate, BIOGRAPHY_GENRE);

        return new Autobiography(AUTO4_TITLE, AUTO4_YEAR, author);
    }

    /**
     * Creates the fifth autobiography: Autobiography of Malcolm X.
     *
     * @return the autobiography object
     */
    private static Autobiography createAuto5()
    {
        final Name authorName;
        final Date birthDate;
        final Date deathDate;
        final Author author;

        authorName = new Name(AUTO5_AUTHOR_FIRST, AUTO5_AUTHOR_LAST);
        birthDate = new Date(AUTO5_AUTHOR_BIRTH_YEAR, AUTO5_AUTHOR_BIRTH_MONTH, AUTO5_AUTHOR_BIRTH_DAY);
        deathDate = new Date(AUTO5_AUTHOR_DEATH_YEAR, AUTO5_AUTHOR_DEATH_MONTH, AUTO5_AUTHOR_DEATH_DAY);
        author = new Author(authorName, birthDate, deathDate, BIOGRAPHY_GENRE);

        return new Autobiography(AUTO5_TITLE, AUTO5_YEAR, author);
    }

    /**
     * Compares two books by publication year and prints the result.
     *
     * @param book1 the first book
     * @param book2 the second book
     */
    private static void compareBooks(final Book book1,
                                     final Book book2)
    {
        final int comparison;

        comparison = book1.compareTo(book2);

        if (comparison > 0)
        {
            System.out.println(book1.getTitle() + " (" + book1.getYearPublished() +
                    ") is older than " + book2.getTitle() + " (" + book2.getYearPublished() + ").");
        }
        else if (comparison < 0)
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
     * Compares two authors by birth date and prints the result.
     *
     * @param author1 the first author
     * @param author2 the second author
     */
    private static void compareAuthors(final Author author1,
                                       final Author author2)
    {
        final int comparison;

        comparison = author1.compareTo(author2);

        if (comparison > 0)
        {
            System.out.println(author1.getName().getFullName() +
                    " is older than " + author2.getName().getFullName() + ".");
        }
        else if (comparison < 0)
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
     * Tests if two biographies are equal (by subject) and prints the result.
     *
     * @param bio1 the first biography
     * @param bio2 the second biography
     */
    private static void testBiographyEquality(final Biography bio1,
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
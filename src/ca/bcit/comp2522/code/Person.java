package ca.bcit.comp2522.code;

/**
 * Represents a person with a name, birth date, and optional death date.
 * Older people are considered "larger" when compared.
 *
 * @author Ziad Malik
 * @version 1.0
 */
public class Person implements Comparable<Person>, Printable, Reversible
{
    private final Date dateOfBirth;
    private final Date dateOfDeath;
    private final Name name;

    /**
     * Constructs a Person with the specified attributes.
     *
     * @param name the person's name (must not be null)
     * @param dateOfBirth the person's date of birth (must not be null)
     * @param dateOfDeath the person's date of death (nullable for living persons)
     * @throws IllegalArgumentException if any required parameter is null
     */
    public Person(final Name name,
                  final Date dateOfBirth,
                  final Date dateOfDeath)
    {
        validateName(name);
        validateDateOfBirth(dateOfBirth);

        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.dateOfDeath = dateOfDeath;
    }

    /**
     * Returns the person's name.
     *
     * @return the name
     */
    public Name getName()
    {
        return name;
    }

    /**
     * Returns the person's date of birth.
     *
     * @return the date of birth
     */
    public Date getDateOfBirth()
    {
        return dateOfBirth;
    }

    /**
     * Returns the person's date of death.
     *
     * @return the date of death, or null if the person is living
     */
    public Date getDateOfDeath()
    {
        return dateOfDeath;
    }

    /**
     * Compares this person to another person by date of birth.
     * Older people are considered "larger".
     *
     * @param other the other person to compare to
     * @return a negative integer if this person is younger, zero if same age, positive if older
     */
    @Override
    public int compareTo(final Person other)
    {
        final int thisYear;
        final int otherYear;

        thisYear = this.dateOfBirth.getYear();
        otherYear = other.dateOfBirth.getYear();

        if (thisYear < otherYear)
        {
            return 1;
        }
        else if (thisYear > otherYear)
        {
            return -1;
        }

        final int thisMonth;
        final int otherMonth;

        thisMonth = this.dateOfBirth.getMonth();
        otherMonth = other.dateOfBirth.getMonth();

        if (thisMonth < otherMonth)
        {
            return 1;
        }
        else if (thisMonth > otherMonth)
        {
            return -1;
        }

        final int thisDay;
        final int otherDay;

        thisDay = this.dateOfBirth.getDay();
        otherDay = other.dateOfBirth.getDay();

        if (thisDay < otherDay)
        {
            return 1;
        }
        else if (thisDay > otherDay)
        {
            return -1;
        }

        return 0;
    }

    /**
     * Prints all attributes of this person.
     */
    @Override
    public void display()
    {
        if (dateOfDeath == null)
        {
            System.out.println("This person's name is " + name.getFullName() +
                    ", born on " + dateOfBirth + ", and is currently living.");
        }
        else
        {
            System.out.println("This person's name is " + name.getFullName() +
                    ", born on " + dateOfBirth + ", and died on " + dateOfDeath + ".");
        }
    }

    /**
     * Prints the full name backward.
     */
    @Override
    public void backward()
    {
        final String fullName;
        final StringBuilder reversed;

        fullName = name.getFullName();
        reversed = new StringBuilder(fullName);
        reversed.reverse();

        System.out.println("The name backward is: " + reversed);
    }

    /**
     * Validates that the name is not null.
     *
     * @param name the name to validate
     * @throws IllegalArgumentException if name is null
     */
    private static void validateName(final Name name)
    {
        if (name == null)
        {
            throw new IllegalArgumentException("Name must not be null.");
        }
    }

    /**
     * Validates that the date of birth is not null.
     *
     * @param dateOfBirth the date of birth to validate
     * @throws IllegalArgumentException if dateOfBirth is null
     */
    private static void validateDateOfBirth(final Date dateOfBirth)
    {
        if (dateOfBirth == null)
        {
            throw new IllegalArgumentException("Date of birth must not be null.");
        }
    }
}
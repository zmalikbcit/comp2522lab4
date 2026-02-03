package ca.bcit.comp2522.code;

/**
 * Represents objects that can print their details.
 * All implementing classes must display every instance variable including those in parent classes.
 *
 * @author Ziad Malik
 * @version 1.0
 */
public interface Printable
{
    /**
     * Prints every instance variable in a sentence format.
     * Must include instance variables from parent classes as well.
     */
    void display();
}
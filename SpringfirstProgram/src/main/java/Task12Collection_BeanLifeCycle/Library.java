package Task12Collection_BeanLifeCycle;

import java.util.List;
import java.util.Set;
import java.util.Map;

public class Library
{
    String libraryName;
    List<String> books;
    Set<String> authors;
    Map<String, Integer> bookQuantity;

    // Constructor Injection
    public Library(String libraryName)
    {
        this.libraryName = libraryName;
    }

    // Setter Injection
    public void setBooks(List<String> books)
    {
        this.books = books;
    }

    public void setAuthors(Set<String> authors)
    {
        this.authors = authors;
    }

    public void setBookQuantity(Map<String, Integer> bookQuantity)
    {
        this.bookQuantity = bookQuantity;
    }

    public void init()
    {
        System.out.println("Library bean initialized successfully.");
    }

    public void displayLibraryDetails()
    {
        System.out.println("Library Name: " + libraryName);

        System.out.println("Books: " + books);

        System.out.println("Authors: " + authors);

        System.out.println("Available Book Quantity:");

        for(Map.Entry<String, Integer> entry : bookQuantity.entrySet())
        {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }

    public void destroy()
    {
        System.out.println("Library bean destroyed successfully.");
    }
}
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Library implements Cloneable {
    private String name;
    private String address;
    private List<Book> books;

    public Library(String name, String address) {
        this.name    = name;
        this.address = address;
        this.books   = new ArrayList<>();
    }

    public String getName()    { return name; }
    public String getAddress() { return address; }

    public void addBook(Book book) {
        books.add(book);
    }

    public boolean removeBook(Book book) {
        return books.remove(book);
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    public int totalBooks() {
        return books.size();
    }

    public Book findByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) return b;
        }
        return null;
    }

    public List<Book> findByAuthor(String author) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getAuthor().equalsIgnoreCase(author)) result.add(b);
        }
        return result;
    }

    public double totalValue() {
        double sum = 0;
        for (Book b : books) sum += b.getPrice();
        return sum;
    }

    @Override
    public String toString() {
        return "Library{" +
                "name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", booksCount=" + books.size() +
                ", totalValue=" + String.format("%.2f", totalValue()) +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Library library = (Library) o;
        return Objects.equals(name, library.name) &&
               Objects.equals(address, library.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, address);
    }

    @Override
    public Library clone() {
        try {
            Library copy = (Library) super.clone();
            copy.books = new ArrayList<>();
            for (Book b : this.books) {
                copy.books.add(b.clone());
            }
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}

/** @author ანი ჭიჭინაძე */

package homework7;

public class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title) {
        this(title, "Unknown", 0);
    }

    public Book(String title, String author) {
        this(title, author, 0);
    }

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public void print() {
        System.out.println(title + " by " + author + " (" + year + ")");
    }

    public static void main(String[] args) {
        new Book("Java").print();
        new Book("Java", "Bloch").print();
        new Book("Java", "Bloch", 2020).print();
    }

}

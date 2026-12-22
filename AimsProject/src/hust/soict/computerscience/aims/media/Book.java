package hust.soict.computerscience.aims.media;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Book extends Media {
    private List<String> authors = new ArrayList<String>();

    public Book() {
        super();
    }

    public Book(String title) {
        super(title);
    }

    public Book(String title, String category, float cost) {
        super(title, category, cost);
    }

    public Book(int id, String title, String category, float cost) {
        super(id, title, category, cost);
    }

    public Book(int id, String title, String category, float cost, List<String> authors) {
        super(id, title, category, cost);
        if (authors != null) {
            this.authors = new ArrayList<String>(authors);
        }
    }

    public void addAuthor(String authorName) {
        if (authorName == null || authorName.isEmpty()) {
            return;
        }
        if (authors.contains(authorName)) {
            System.out.println("Author already exists: " + authorName);
        } else {
            authors.add(authorName);
        }
    }

    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
        } else {
            System.out.println("Author not found: " + authorName);
        }
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Book - %s - %s - %s: %.2f $",
                getTitle(), getCategory(), String.join(", ", authors), getCost());
    }
}

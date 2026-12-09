package LibraryManagementSystem.domain;

import java.util.List;

//Represents the logical book, not a physical copy.
public class Book {
    private final String isnbn;
    private final String title;
    private final List<Author> authors;
    private final String category;

    public Book(List<Author> authors, String category, String isnbn, String title) {
        this.authors = authors;
        this.category = category;
        this.isnbn = isnbn;
        this.title = title;
    }

    public String getIsnbn() {
        return isnbn;
    }

}

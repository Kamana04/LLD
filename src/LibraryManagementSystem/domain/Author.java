package LibraryManagementSystem.domain;

public class Author {
    private final String authorId;
    private final String name;

    public Author(String authorId, String name) {
        this.authorId = authorId;
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

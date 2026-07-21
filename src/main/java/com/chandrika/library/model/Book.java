package com.chandrika.library.model;

import java.util.Objects;

public class Book {
    private final String id;
    private final String title;
    private final String author;
    private BookStatus status;

    public Book(String id, String title, String author) {
        this.id = requireNonBlank(id, "Book ID");
        this.title = requireNonBlank(title, "Book title");
        this.author = requireNonBlank(author, "Book author");
        this.status = BookStatus.AVAILABLE;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public BookStatus getStatus() {
        return status;
    }

    public boolean isAvailable() {
        return status == BookStatus.AVAILABLE;
    }

    public void issue() {
        status = BookStatus.ISSUED;
    }

    public void returnBook() {
        status = BookStatus.AVAILABLE;
    }

    private static String requireNonBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return id.equals(book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Book{" +
                "id='" + id + '\'' +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", status=" + status +
                '}';
    }
}

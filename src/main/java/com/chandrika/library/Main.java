package com.chandrika.library;

import com.chandrika.library.exception.BookNotAvailableException;
import com.chandrika.library.model.Book;
import com.chandrika.library.model.Member;
import com.chandrika.library.repository.InMemoryBookRepository;
import com.chandrika.library.repository.InMemoryIssueRecordRepository;
import com.chandrika.library.repository.InMemoryMemberRepository;
import com.chandrika.library.service.LibraryService;
import com.chandrika.library.service.LibraryServiceImpl;

public class Main {

    public static void main(String[] args) {
        LibraryService libraryService = createLibraryService();

        System.out.println("=== Library Management System ===");
        System.out.println();

        Book cleanCode = new Book(
                "B001",
                "Clean Code",
                "Robert C. Martin"
        );

        Book effectiveJava = new Book(
                "B002",
                "Effective Java",
                "Joshua Bloch"
        );

        libraryService.addBook(cleanCode);
        libraryService.addBook(effectiveJava);

        System.out.println("Book added successfully: " + cleanCode.getTitle());
        System.out.println("Book added successfully: " + effectiveJava.getTitle());

        Member member = new Member(
                "M001",
                "Chandrika",
                "chandrika@example.com"
        );

        libraryService.registerMember(member);

        System.out.println(
                "Member registered successfully: " + member.getName()
        );
        System.out.println();

        libraryService.issueBook("B001", "M001");

        System.out.println(
                "Book issued successfully: "
                        + cleanCode.getTitle()
                        + " -> "
                        + member.getName()
        );

        try {
            libraryService.issueBook("B001", "M001");
        } catch (BookNotAvailableException exception) {
            System.out.println("Error: " + exception.getMessage());
        }

        libraryService.returnBook("B001");

        System.out.println(
                "Book returned successfully: " + cleanCode.getTitle()
        );

        libraryService.issueBook("B001", "M001");

        System.out.println(
                "Book issued successfully again: "
                        + cleanCode.getTitle()
                        + " -> "
                        + member.getName()
        );

        System.out.println();
        System.out.println("Current book status:");
        libraryService.getAllBooks()
                .forEach(book -> System.out.println(
                        book.getId()
                                + " | "
                                + book.getTitle()
                                + " | "
                                + book.getStatus()
                ));
    }

    private static LibraryService createLibraryService() {
        return new LibraryServiceImpl(
                new InMemoryBookRepository(),
                new InMemoryMemberRepository(),
                new InMemoryIssueRecordRepository()
        );
    }
}

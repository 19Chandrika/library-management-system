package com.chandrika.library.service;

import com.chandrika.library.model.Book;
import com.chandrika.library.model.IssueRecord;
import com.chandrika.library.model.Member;

import java.util.List;

public interface LibraryService {
    void addBook(Book book);
    void registerMember(Member member);
    void issueBook(String bookId, String memberId);
    void returnBook(String bookId);
    Book getBook(String bookId);
    Member getMember(String memberId);
    List<Book> getAllBooks();
    List<Member> getAllMembers();
    List<IssueRecord> getIssueHistory();
}

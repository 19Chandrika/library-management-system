package com.chandrika.library.service;

import com.chandrika.library.exception.BookNotAvailableException;
import com.chandrika.library.exception.BookNotFoundException;
import com.chandrika.library.exception.DuplicateEntityException;
import com.chandrika.library.exception.MemberNotFoundException;
import com.chandrika.library.model.Book;
import com.chandrika.library.model.IssueRecord;
import com.chandrika.library.model.Member;
import com.chandrika.library.repository.BookRepository;
import com.chandrika.library.repository.IssueRecordRepository;
import com.chandrika.library.repository.MemberRepository;

import java.util.List;

public class LibraryServiceImpl implements LibraryService {
    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final IssueRecordRepository issueRecordRepository;

    public LibraryServiceImpl(
            BookRepository bookRepository,
            MemberRepository memberRepository,
            IssueRecordRepository issueRecordRepository
    ) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.issueRecordRepository = issueRecordRepository;
    }

    @Override
    public void addBook(Book book) {
        if (bookRepository.findById(book.getId()).isPresent()) {
            throw new DuplicateEntityException(
                    "Book already exists: " + book.getId()
            );
        }

        bookRepository.save(book);
    }

    @Override
    public void registerMember(Member member) {
        if (memberRepository.findById(member.getId()).isPresent()) {
            throw new DuplicateEntityException(
                    "Member already exists: " + member.getId()
            );
        }

        memberRepository.save(member);
    }

    @Override
    public void issueBook(String bookId, String memberId) {
        Book book = getBook(bookId);
        getMember(memberId);

        if (!book.isAvailable()) {
            throw new BookNotAvailableException(bookId);
        }

        book.issue();
        issueRecordRepository.save(new IssueRecord(bookId, memberId));
    }

    @Override
    public void returnBook(String bookId) {
        Book book = getBook(bookId);

        if (book.isAvailable()) {
            throw new IllegalStateException(
                    "Book is not currently issued: " + bookId
            );
        }

        IssueRecord issueRecord = issueRecordRepository
                .findActiveByBookId(bookId)
                .orElseThrow(() -> new IllegalStateException(
                        "Active issue record not found for book: " + bookId
                ));

        issueRecord.markReturned();
        book.returnBook();
    }

    @Override
    public Book getBook(String bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException(bookId));
    }

    @Override
    public Member getMember(String memberId) {
        return memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException(memberId));
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    @Override
    public List<IssueRecord> getIssueHistory() {
        return issueRecordRepository.findAll();
    }
}

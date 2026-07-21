package com.chandrika.library.model;

import java.time.LocalDateTime;

public class IssueRecord {
    private final String bookId;
    private final String memberId;
    private final LocalDateTime issuedAt;
    private LocalDateTime returnedAt;

    public IssueRecord(String bookId, String memberId) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issuedAt = LocalDateTime.now();
    }

    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public LocalDateTime getIssuedAt() {
        return issuedAt;
    }

    public LocalDateTime getReturnedAt() {
        return returnedAt;
    }

    public boolean isActive() {
        return returnedAt == null;
    }

    public void markReturned() {
        if (returnedAt == null) {
            returnedAt = LocalDateTime.now();
        }
    }

    @Override
    public String toString() {
        return "IssueRecord{" +
                "bookId='" + bookId + '\'' +
                ", memberId='" + memberId + '\'' +
                ", issuedAt=" + issuedAt +
                ", returnedAt=" + returnedAt +
                '}';
    }
}

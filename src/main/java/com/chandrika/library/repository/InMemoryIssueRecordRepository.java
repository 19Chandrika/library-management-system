package com.chandrika.library.repository;

import com.chandrika.library.model.IssueRecord;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryIssueRecordRepository implements IssueRecordRepository {
    private final List<IssueRecord> issueRecords = new ArrayList<>();

    @Override
    public void save(IssueRecord issueRecord) {
        issueRecords.add(issueRecord);
    }

    @Override
    public Optional<IssueRecord> findActiveByBookId(String bookId) {
        return issueRecords.stream()
                .filter(record -> record.getBookId().equals(bookId))
                .filter(IssueRecord::isActive)
                .findFirst();
    }

    @Override
    public List<IssueRecord> findAll() {
        return new ArrayList<>(issueRecords);
    }
}

package com.chandrika.library.repository;

import com.chandrika.library.model.IssueRecord;

import java.util.List;
import java.util.Optional;

public interface IssueRecordRepository {
    void save(IssueRecord issueRecord);
    Optional<IssueRecord> findActiveByBookId(String bookId);
    List<IssueRecord> findAll();
}

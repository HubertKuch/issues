package io.github.hubertkuch.issues.domain.repository;

import io.github.hubertkuch.issues.domain.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

import io.github.hubertkuch.issues.domain.model.IssueStatus;
import java.util.List;

public interface IssueRepository extends JpaRepository<Issue, UUID> {
    List<Issue> findAllByStatus(IssueStatus status);
}

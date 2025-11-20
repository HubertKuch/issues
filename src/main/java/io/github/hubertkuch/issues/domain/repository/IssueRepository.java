package io.github.hubertkuch.issues.domain.repository;

import io.github.hubertkuch.issues.domain.Issue;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface IssueRepository extends JpaRepository<Issue, UUID> {
}

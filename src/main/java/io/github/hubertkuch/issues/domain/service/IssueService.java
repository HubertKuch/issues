package io.github.hubertkuch.issues.domain.service;

import io.github.hubertkuch.issues.domain.Issue;
import io.github.hubertkuch.issues.domain.repository.IssueRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class IssueService {

    private final IssueRepository issueRepository;

    public IssueService(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    @Transactional
    public Issue createIssue(String title, String description) {
        Issue issue = new Issue(title, description);
        return issueRepository.save(issue);
    }
}

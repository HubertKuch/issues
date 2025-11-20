package io.github.hubertkuch.issues.domain.service;

import io.github.hubertkuch.issues.domain.Issue;
import io.github.hubertkuch.issues.domain.model.IssueStatus;
import io.github.hubertkuch.issues.web.dto.IssueDto;
import io.github.hubertkuch.issues.web.dto.StatusDto;
import io.github.hubertkuch.issues.web.mapper.IssueMapper;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

@Service
public class IssueService {

    private final List<Issue> issues = new CopyOnWriteArrayList<>();
    private final IssueMapper issueMapper;

    public IssueService(IssueMapper issueMapper) {
        this.issueMapper = issueMapper;
    }

    public IssueDto createIssue(String title, String description) {
        var issue = new Issue(title, description);
        issues.add(issue);

        return issueMapper.toDto(issue);
    }

    public List<IssueDto> getAllIssues() {
        return issueMapper.toDto(issues);
    }

    public List<StatusDto> getAllIssueStatuses() {
        return Arrays.stream(IssueStatus.values())
                .map(status -> new StatusDto(status.name()))
                .collect(Collectors.toList());
    }
    
    public IssueDto changeIssueStatus(UUID issueId, IssueStatus newStatus) {
        Optional<Issue> optionalIssue = issues.stream()
                .filter(i -> i.getId().equals(issueId))
                .findFirst();

        if (optionalIssue.isEmpty()) {
            throw new NoSuchElementException("Issue with id " + issueId + " not found.");
        }

        Issue issue = optionalIssue.get();
        issue.changeStatus(newStatus);
        return issueMapper.toDto(issue);
    }

    public List<IssueDto> getIssuesByStatus(IssueStatus status) {
        return issueMapper.toDto(issues.stream()
                .filter(issue -> issue.getStatus().equals(status))
                .collect(Collectors.toList()));
    }
}
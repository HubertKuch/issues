package io.github.hubertkuch.issues.domain.service;

import io.github.hubertkuch.issues.domain.Issue;
import io.github.hubertkuch.issues.domain.model.IssueStatus;
import io.github.hubertkuch.issues.web.dto.IssueDto;
import io.github.hubertkuch.issues.web.dto.StatusDto;
import io.github.hubertkuch.issues.web.mapper.IssueMapper;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class IssueService {

    private final ConcurrentHashMap<UUID, Issue> issues = new ConcurrentHashMap<>();
    private final IssueMapper issueMapper;

    public IssueService(IssueMapper issueMapper) {
        this.issueMapper = issueMapper;

    }

    public IssueDto createIssue(String title, String description, IssueStatus status) {
        Issue issue = new Issue(title, description, status);
        issues.put(issue.getId(), issue);
        return issueMapper.toDto(issue);
    }

    public List<IssueDto> getAllIssues() {
        return issueMapper.toDto(new ArrayList<>(issues.values()));
    }

    public List<StatusDto> getAllIssueStatuses() {
        return Arrays.stream(IssueStatus.values())
                .map(status -> new StatusDto(status.name()))
                .collect(Collectors.toList());
    }
    
    public IssueDto changeIssueStatus(UUID issueId, IssueStatus newStatus) {
        Issue issue = issues.get(issueId);

        if (issue == null) {
            throw new NoSuchElementException("Issue with id " + issueId + " not found.");
        }

        issue.changeStatus(newStatus);
        issues.put(issueId, issue);
        return issueMapper.toDto(issue);
    }

    public List<IssueDto> getIssuesByStatus(IssueStatus status) {
        return issueMapper.toDto(issues.values().stream()
                .filter(issue -> issue.getStatus().equals(status))
                .collect(Collectors.toList()));
    }
}
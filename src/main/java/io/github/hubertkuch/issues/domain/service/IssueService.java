package io.github.hubertkuch.issues.domain.service;

import io.github.hubertkuch.issues.domain.Issue;
import io.github.hubertkuch.issues.domain.model.IssueStatus;
import io.github.hubertkuch.issues.domain.repository.IssueRepository;
import io.github.hubertkuch.issues.web.dto.IssueDto;
import io.github.hubertkuch.issues.web.dto.StatusDto;
import io.github.hubertkuch.issues.web.mapper.IssueMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class IssueService {

    private final IssueRepository issueRepository;
    private final IssueMapper issueMapper;

    public IssueService(IssueRepository issueRepository, IssueMapper issueMapper) {
        this.issueRepository = issueRepository;
        this.issueMapper = issueMapper;
    }

    @Transactional
    public IssueDto createIssue(String title, String description, IssueStatus status) {
        Issue issue = new Issue(title, description, status);
        return issueMapper.toDto(issueRepository.save(issue));
    }

    @Transactional(readOnly = true)
    public List<IssueDto> getAllIssues() {
        return issueMapper.toDto(issueRepository.findAll());
    }

    @Transactional(readOnly = true)
    public List<StatusDto> getAllIssueStatuses() {
        return Arrays.stream(IssueStatus.values())
                .map(status -> new StatusDto(status.name()))
                .collect(Collectors.toList());
    }
    
    @Transactional
    public IssueDto changeIssueStatus(UUID issueId, IssueStatus newStatus) {
        Issue issue = issueRepository.findById(issueId)
                .orElseThrow(() -> new NoSuchElementException("Issue with id " + issueId + " not found."));
        issue.changeStatus(newStatus);
        return issueMapper.toDto(issueRepository.save(issue));
    }

    @Transactional(readOnly = true)
    public List<IssueDto> getIssuesByStatus(IssueStatus status) {
        return issueMapper.toDto(issueRepository.findAllByStatus(status));
    }
}

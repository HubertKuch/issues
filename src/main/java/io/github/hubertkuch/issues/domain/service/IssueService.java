package io.github.hubertkuch.issues.domain.service;

import io.github.hubertkuch.issues.domain.Issue;
import io.github.hubertkuch.issues.domain.repository.IssueRepository;
import io.github.hubertkuch.issues.web.dto.IssueDto;
import io.github.hubertkuch.issues.web.mapper.IssueMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class IssueService {

    private final IssueRepository issueRepository;
    private final IssueMapper issueMapper;

    public IssueService(IssueRepository issueRepository, IssueMapper issueMapper) {
        this.issueRepository = issueRepository;
        this.issueMapper = issueMapper;
    }

    @Transactional
    public Issue createIssue(String title, String description) {
        Issue issue = new Issue(title, description);
        return issueRepository.save(issue);
    }

    @Transactional(readOnly = true)
    public List<IssueDto> getAllIssues() {
        return issueMapper.toDto(issueRepository.findAll());
    }
}

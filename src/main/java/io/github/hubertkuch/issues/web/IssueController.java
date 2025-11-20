package io.github.hubertkuch.issues.web;

import io.github.hubertkuch.issues.domain.Issue;
import io.github.hubertkuch.issues.domain.service.IssueService;
import io.github.hubertkuch.issues.web.dto.CreateIssueRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    public ResponseEntity<Issue> createIssue(@Valid @RequestBody CreateIssueRequest request) {
        Issue createdIssue = issueService.createIssue(request.title(), request.description());
        return new ResponseEntity<>(createdIssue, HttpStatus.CREATED);
    }
}

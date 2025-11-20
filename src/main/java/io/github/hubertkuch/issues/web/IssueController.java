package io.github.hubertkuch.issues.web;

import io.github.hubertkuch.issues.domain.service.IssueService;
import io.github.hubertkuch.issues.web.dto.CreateIssueRequest;
import io.github.hubertkuch.issues.web.dto.IssueDto;
import io.github.hubertkuch.issues.web.mapper.IssueMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;
    private final IssueMapper issueMapper;

    public IssueController(IssueService issueService, IssueMapper issueMapper) {
        this.issueService = issueService;
        this.issueMapper = issueMapper;
    }

    @PostMapping
    public ResponseEntity<IssueDto> createIssue(@Valid @RequestBody CreateIssueRequest request) {
        var createdIssue = issueService.createIssue(request.title(), request.description());
        return new ResponseEntity<>(issueMapper.toDto(createdIssue), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<IssueDto>> getAllIssues() {
        return ResponseEntity.ok(issueService.getAllIssues());
    }
}

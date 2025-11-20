package io.github.hubertkuch.issues.web;

import io.github.hubertkuch.issues.domain.service.IssueService;
import io.github.hubertkuch.issues.web.dto.CreateIssueRequest;
import io.github.hubertkuch.issues.web.dto.IssueDto;
import io.github.hubertkuch.issues.web.dto.StatusDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

import io.github.hubertkuch.issues.domain.model.IssueStatus;
import io.github.hubertkuch.issues.web.dto.ChangeStatusRequest;


@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    public ResponseEntity<IssueDto> createIssue(@Valid @RequestBody CreateIssueRequest request) {
        var createdIssue = issueService.createIssue(request.title(), request.description(), request.status());
        return new ResponseEntity<>(createdIssue, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<IssueDto>> getAllIssues(@RequestParam(required = false) IssueStatus status) {
        if (status != null) {
            return ResponseEntity.ok(issueService.getIssuesByStatus(status));
        }
        return ResponseEntity.ok(issueService.getAllIssues());
    }

    @GetMapping("/statuses")
    public ResponseEntity<List<StatusDto>> getAllIssueStatuses() {
        return ResponseEntity.ok(issueService.getAllIssueStatuses());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<IssueDto> changeIssueStatus(@PathVariable UUID id, @RequestBody @Valid ChangeStatusRequest request) {
        IssueStatus newStatus = IssueStatus.valueOf(request.newStatus().toUpperCase());
        return ResponseEntity.ok(issueService.changeIssueStatus(id, newStatus));
    }
}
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
import java.util.NoSuchElementException;
import java.util.UUID;

import io.github.hubertkuch.issues.domain.model.IssueStatus;
import io.github.hubertkuch.issues.web.dto.StatusDto;
import io.github.hubertkuch.issues.web.dto.ChangeStatusRequest;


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

    @PutMapping("/{id}/status")
    public ResponseEntity<IssueDto> changeIssueStatus(@PathVariable UUID id, @RequestBody @Valid ChangeStatusRequest request) {
        try {
            IssueStatus newStatus = IssueStatus.valueOf(request.newStatus().toUpperCase());
            return ResponseEntity.ok(issueService.changeIssueStatus(id, newStatus));
        } catch (NoSuchElementException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
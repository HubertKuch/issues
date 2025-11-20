package io.github.hubertkuch.issues.web.dto;

import io.github.hubertkuch.issues.domain.model.IssueStatus;

import java.util.UUID;

public record IssueDto(UUID id, String title, IssueStatus status) {
}

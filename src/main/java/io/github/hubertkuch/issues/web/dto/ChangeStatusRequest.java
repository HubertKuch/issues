package io.github.hubertkuch.issues.web.dto;

import jakarta.validation.constraints.NotBlank;

public record ChangeStatusRequest(
        @NotBlank(message = "New status cannot be blank")
        String newStatus
) {
}

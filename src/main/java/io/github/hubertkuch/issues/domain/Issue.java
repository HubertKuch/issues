package io.github.hubertkuch.issues.domain;

import io.github.hubertkuch.issues.domain.model.IssueStatus;
import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Issue {
    @Id
    @Column(columnDefinition = "BINARY(16)")
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id = UUID.randomUUID();
    private String title;
    private String description;
    @Enumerated(EnumType.STRING)
    private IssueStatus status;

    @PrePersist
    protected void init() {
        if (this.id == null) {
            this.id = UUID.randomUUID();
        }
    }

    protected Issue() {
        // For JPA
    }

    public Issue(String title, String description) {
        this(title, description, IssueStatus.TODO);
    }

    public Issue(String title, String description, IssueStatus status) {
        this.title = title;
        this.description = description;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public void changeStatus(IssueStatus newStatus) {
        this.status = newStatus;
    }

    protected void setStatus(IssueStatus status) {
        this.status = status;
    }

    protected void setId(UUID id) {
        this.id = id;
    }

    protected void setDescription(String description) {
        this.description = description;
    }

    protected void setTitle(String title) {
        this.title = title;
    }
}

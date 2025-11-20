package io.github.hubertkuch.issues.domain.service;

import io.github.hubertkuch.issues.domain.model.IssueStatus;
import io.github.hubertkuch.issues.domain.repository.IssueRepository;
import io.github.hubertkuch.issues.web.dto.IssueDto;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.containers.MySQLContainer;

import java.util.List;
import java.util.NoSuchElementException;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

@SpringBootTest
class IssueServiceTest {

    static MySQLContainer<?> mysqlContainer = new MySQLContainer<>("mysql:8.0");

    @BeforeAll
    static void beforeAll() {
        mysqlContainer.start();
    }

    @DynamicPropertySource
    static void databaseProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mysqlContainer::getJdbcUrl);
        registry.add("spring.datasource.username", mysqlContainer::getUsername);
        registry.add("spring.datasource.password", mysqlContainer::getPassword);
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "create");
        registry.add("spring.jpa.open-in-view", () -> "false");
    }

    @Autowired
    private IssueService issueService;

    @Autowired
    private IssueRepository issueRepository;

    @Test
    @Transactional
    void shouldCreateIssue() {
        // given
        String title = "Test Issue";
        String description = "Test Description";

        // when
        IssueDto createdIssue = issueService.createIssue(title, description, IssueStatus.TODO);

        // then
        assertThat(createdIssue.id()).isNotNull();
        assertThat(createdIssue.title()).isEqualTo(title);
        assertThat(createdIssue.status()).isEqualTo(IssueStatus.TODO);
    }

    @Test
    @Transactional
    void shouldGetAllIssues() {
        // given
        issueService.createIssue("Issue 1", "Desc 1", IssueStatus.TODO);
        issueService.createIssue("Issue 2", "Desc 2", IssueStatus.TODO);

        // when
        List<IssueDto> issues = issueService.getAllIssues();

        // then
        assertThat(issues).hasSize(2);
    }
    
    @Test
    void shouldReturnEmptyListWhenNoIssues() {
        // when
        List<IssueDto> issues = issueService.getAllIssues();

        // then
        assertThat(issues).isEmpty();
    }

    @Test
    void shouldGetAllIssueStatuses() {
        // when
        var statuses = issueService.getAllIssueStatuses();

        // then
        assertThat(statuses).hasSize(3);
        assertThat(statuses.get(0).name()).isEqualTo("TODO");
        assertThat(statuses.get(1).name()).isEqualTo("IN_PROGRESS");
        assertThat(statuses.get(2).name()).isEqualTo("DONE");
    }

    @Test
    @Transactional
    void shouldChangeIssueStatus() {
        // given
        IssueDto createdIssue = issueService.createIssue("Test Issue", "Test Description", IssueStatus.TODO);

        // when
        IssueDto updatedIssue = issueService.changeIssueStatus(createdIssue.id(), IssueStatus.IN_PROGRESS);

        // then
        assertThat(updatedIssue.status()).isEqualTo(IssueStatus.IN_PROGRESS);
    }

    @Test
    void shouldThrowExceptionWhenChangingStatusOfNonExistentIssue() {
        // given
        var nonExistentId = java.util.UUID.randomUUID();

        // when & then
        assertThatThrownBy(() -> issueService.changeIssueStatus(nonExistentId, IssueStatus.IN_PROGRESS))
                .isInstanceOf(NoSuchElementException.class);
    }
    
    @Test
    @Transactional
    void shouldChangeIssueStatusToSameStatus() {
        // given
        IssueDto createdIssue = issueService.createIssue("Test Issue", "Test Description", IssueStatus.TODO);

        // when
        IssueDto updatedIssue = issueService.changeIssueStatus(createdIssue.id(), IssueStatus.TODO);

        // then
        assertThat(updatedIssue.status()).isEqualTo(IssueStatus.TODO);
    }
}

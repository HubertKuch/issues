package io.github.hubertkuch.issues.web.mapper;

import io.github.hubertkuch.issues.domain.Issue;
import io.github.hubertkuch.issues.web.dto.IssueDto;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface IssueMapper {

    IssueDto toDto(Issue issue);

    List<IssueDto> toDto(List<Issue> issues);
}

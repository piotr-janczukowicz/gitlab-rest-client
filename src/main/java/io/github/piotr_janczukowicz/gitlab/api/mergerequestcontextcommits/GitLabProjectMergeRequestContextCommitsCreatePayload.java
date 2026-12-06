package io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestContextCommitsCreatePayload(List<String> commits) {
    public GitLabProjectMergeRequestContextCommitsCreatePayload {
        commits = ListUtils.copyOf(commits, "commits");
    }
}

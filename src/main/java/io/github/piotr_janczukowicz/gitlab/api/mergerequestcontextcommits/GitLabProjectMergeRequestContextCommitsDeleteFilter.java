package io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMergeRequestContextCommitsDeleteFilter(List<String> commits) {
    public GitLabProjectMergeRequestContextCommitsDeleteFilter {
        commits = ListUtils.copyOf(commits, "commits");
    }

    public static GitLabProjectMergeRequestContextCommitsDeleteFilter of(final List<String> commits) {
        return GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder.builder()
                .commits(commits)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().list("commits", commits).build();
    }
}

package io.github.piotr_janczukowicz.gitlab.api.composerdistributions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectComposerDistributionsCallArchiveFilter(String sha) {
    public GitLabProjectComposerDistributionsCallArchiveFilter {
        requireNotBlank(sha, "sha");
    }

    public static GitLabProjectComposerDistributionsCallArchiveFilter of(final String sha) {
        return GitLabProjectComposerDistributionsCallArchiveFilterBuilder.builder()
                .sha(sha)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("sha", sha).build();
    }
}

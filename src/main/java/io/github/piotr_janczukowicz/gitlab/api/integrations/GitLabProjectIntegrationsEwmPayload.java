package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsEwmPayload(
        String projectUrl,
        String issuesUrl,
        String newIssueUrl,
        @Nullable Boolean pushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsEwmPayload {
        requireNonNull(projectUrl, "projectUrl");
        requireNonNull(issuesUrl, "issuesUrl");
        requireNonNull(newIssueUrl, "newIssueUrl");
    }
}

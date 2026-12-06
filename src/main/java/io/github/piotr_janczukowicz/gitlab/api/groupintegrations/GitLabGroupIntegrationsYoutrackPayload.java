package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsYoutrackPayload(
        String projectUrl,
        String issuesUrl,
        @Nullable Boolean pushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabGroupIntegrationsYoutrackPayload {
        requireNonNull(projectUrl, "projectUrl");
        requireNonNull(issuesUrl, "issuesUrl");
    }
}

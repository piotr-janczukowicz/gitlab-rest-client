package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsPipelinesEmailPayload(
        String recipients,
        @Nullable Boolean notifyOnlyBrokenPipelines,
        @Nullable Boolean notifyOnlyWhenPipelineStatusChanges,
        @Nullable Boolean notifyOnlyDefaultBranch,
        @Nullable String branchesToBeNotified,
        @Nullable Boolean notifyChildPipelines,
        @Nullable Boolean pipelineEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsPipelinesEmailPayload {
        requireNonNull(recipients, "recipients");
    }
}

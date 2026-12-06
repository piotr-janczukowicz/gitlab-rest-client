package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsEmailsOnPushPayload(
        @Nullable Boolean sendFromCommitterEmail,
        @Nullable Boolean disableDiffs,
        @Nullable String branchesToBeNotified,
        String recipients,
        @Nullable Boolean pushEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsEmailsOnPushPayload {
        requireNonNull(recipients, "recipients");
    }
}

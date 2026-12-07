package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsDiscordServicePayload(
        String webhook,
        @Nullable Boolean notifyOnlyBrokenPipelines,
        @Nullable Boolean notifyOnlyWhenPipelineStatusChanges,
        @Nullable String branchesToBeNotified,
        @Nullable String pushChannel,
        @Nullable String issueChannel,
        @Nullable String incidentChannel,
        @Nullable String alertChannel,
        @Nullable String confidentialIssueChannel,
        @Nullable String mergeRequestChannel,
        @Nullable String noteChannel,
        @Nullable String confidentialNoteChannel,
        @Nullable String tagPushChannel,
        @Nullable String deploymentChannel,
        @Nullable String pipelineChannel,
        @Nullable String wikiPageChannel,
        @Nullable String vulnerabilityChannel,
        @Nullable Boolean pushEvents,
        @Nullable Boolean issuesEvents,
        @Nullable Boolean confidentialIssuesEvents,
        @Nullable Boolean workItemEvents,
        @Nullable Boolean confidentialWorkItemEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean noteEvents,
        @Nullable Boolean confidentialNoteEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean pipelineEvents,
        @Nullable Boolean wikiPageEvents,
        @Nullable Boolean deploymentEvents,
        @Nullable Boolean useInheritedSettings,

        @Nullable Map<String, Object> filter) {
    public GitLabProjectIntegrationsDiscordServicePayload {
        requireNonNull(webhook, "webhook");
        filter = MapUtils.deepCopy(filter);
    }
}

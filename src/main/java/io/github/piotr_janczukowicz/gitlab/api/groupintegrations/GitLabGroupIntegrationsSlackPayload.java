package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsSlackPayload(
        String webhook,
        @Nullable String username,
        @Nullable String channel,
        @Nullable Boolean notifyOnlyBrokenPipelines,
        @Nullable Boolean notifyOnlyWhenPipelineStatusChanges,
        @Nullable String branchesToBeNotified,
        @Nullable String labelsToBeNotified,
        @Nullable String labelsToBeNotifiedBehavior,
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
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean noteEvents,
        @Nullable Boolean confidentialNoteEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean pipelineEvents,
        @Nullable Boolean wikiPageEvents,
        @Nullable Boolean deploymentEvents,
        @Nullable Boolean incidentEvents,
        @Nullable Boolean workItemEvents,
        @Nullable Boolean confidentialWorkItemEvents,
        @Nullable Boolean vulnerabilityEvents,
        @Nullable Boolean alertEvents,
        @Nullable Boolean useInheritedSettings,

        @Nullable Map<String, Object> filter) {
    public GitLabGroupIntegrationsSlackPayload {
        requireNonNull(webhook, "webhook");
        filter = MapUtils.deepCopy(filter);
    }
}

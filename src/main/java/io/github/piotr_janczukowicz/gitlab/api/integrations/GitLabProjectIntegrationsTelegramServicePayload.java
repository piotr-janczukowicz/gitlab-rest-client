package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsTelegramServicePayload(
        @Nullable String hostname,
        String token,
        String room,
        @Nullable String thread,
        @Nullable Boolean notifyOnlyBrokenPipelines,
        @Nullable Boolean notifyOnlyWhenPipelineStatusChanges,
        @Nullable String branchesToBeNotified,
        @Nullable Boolean disableLinkPreviews,
        @Nullable Boolean pushEvents,
        @Nullable Boolean issuesEvents,
        @Nullable Boolean confidentialIssuesEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean noteEvents,
        @Nullable Boolean confidentialNoteEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean pipelineEvents,
        @Nullable Boolean wikiPageEvents,
        @Nullable Boolean incidentEvents,
        @Nullable Boolean workItemEvents,
        @Nullable Boolean confidentialWorkItemEvents,
        @Nullable Boolean vulnerabilityEvents,
        @Nullable Boolean useInheritedSettings,

        @Nullable Map<String, Object> filter) {
    public GitLabProjectIntegrationsTelegramServicePayload {
        requireNonNull(token, "token");
        requireNonNull(room, "room");
        filter = MapUtils.deepCopy(filter);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsTelegramServicePayload[hostname=" + hostname + ", token=<redacted>, room="
                + room + ", thread=" + thread + ", notifyOnlyBrokenPipelines=" + notifyOnlyBrokenPipelines
                + ", notifyOnlyWhenPipelineStatusChanges=" + notifyOnlyWhenPipelineStatusChanges
                + ", branchesToBeNotified=" + branchesToBeNotified + ", disableLinkPreviews=" + disableLinkPreviews
                + ", pushEvents=" + pushEvents + ", issuesEvents=" + issuesEvents + ", confidentialIssuesEvents="
                + confidentialIssuesEvents + ", mergeRequestsEvents=" + mergeRequestsEvents + ", noteEvents="
                + noteEvents + ", confidentialNoteEvents=" + confidentialNoteEvents + ", tagPushEvents=" + tagPushEvents
                + ", pipelineEvents=" + pipelineEvents + ", wikiPageEvents=" + wikiPageEvents + ", incidentEvents="
                + incidentEvents + ", workItemEvents=" + workItemEvents + ", confidentialWorkItemEvents="
                + confidentialWorkItemEvents + ", vulnerabilityEvents=" + vulnerabilityEvents
                + ", useInheritedSettings=" + useInheritedSettings + ", filter=" + filter + "]";
    }
}

package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWebhooksUpdatePayload(
        @Nullable String url,
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean pushEvents,
        @Nullable String pushEventsBranchFilter,
        @Nullable Boolean issuesEvents,
        @Nullable Boolean confidentialIssuesEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean noteEvents,
        @Nullable Boolean confidentialNoteEvents,
        @Nullable Boolean jobEvents,
        @Nullable Boolean pipelineEvents,
        @Nullable Boolean projectEvents,
        @Nullable Boolean wikiPageEvents,
        @Nullable Boolean deploymentEvents,
        @Nullable Boolean featureFlagEvents,
        @Nullable Boolean releasesEvents,
        @Nullable Boolean milestoneEvents,
        @Nullable Boolean subgroupEvents,
        @Nullable Boolean emojiEvents,
        @Nullable Boolean resourceAccessTokenEvents,
        @Nullable Boolean memberEvents,
        @Nullable Boolean vulnerabilityEvents,
        @Nullable Boolean enableSslVerification,
        @Nullable Boolean logSuccessfulDeliveries,
        @Nullable Boolean logFailedDeliveries,
        @Nullable String token,
        @Nullable String signingToken,
        @Nullable String customWebhookTemplate,
        @Nullable GitLabGroupWebhooksUpdateBranchFilterStrategy branchFilterStrategy,
        @Nullable Boolean duoFlowCallbackEnabled,
        @Nullable List<GitLabGroupWebhooksUpdateUrlVariable> urlVariables,
        @Nullable List<GitLabGroupWebhooksUpdateCustomHeader> customHeaders) {
    public GitLabGroupWebhooksUpdatePayload {
        urlVariables = ListUtils.copy(urlVariables);
        customHeaders = ListUtils.copy(customHeaders);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token}, {@code signingToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupWebhooksUpdatePayload[url=" + url + ", name=" + name + ", description=" + description
                + ", pushEvents=" + pushEvents + ", pushEventsBranchFilter=" + pushEventsBranchFilter
                + ", issuesEvents=" + issuesEvents + ", confidentialIssuesEvents=" + confidentialIssuesEvents
                + ", mergeRequestsEvents=" + mergeRequestsEvents + ", tagPushEvents=" + tagPushEvents + ", noteEvents="
                + noteEvents + ", confidentialNoteEvents=" + confidentialNoteEvents + ", jobEvents=" + jobEvents
                + ", pipelineEvents=" + pipelineEvents + ", projectEvents=" + projectEvents + ", wikiPageEvents="
                + wikiPageEvents + ", deploymentEvents=" + deploymentEvents + ", featureFlagEvents=" + featureFlagEvents
                + ", releasesEvents=" + releasesEvents + ", milestoneEvents=" + milestoneEvents + ", subgroupEvents="
                + subgroupEvents + ", emojiEvents=" + emojiEvents + ", resourceAccessTokenEvents="
                + resourceAccessTokenEvents + ", memberEvents=" + memberEvents + ", vulnerabilityEvents="
                + vulnerabilityEvents + ", enableSslVerification=" + enableSslVerification
                + ", logSuccessfulDeliveries=" + logSuccessfulDeliveries + ", logFailedDeliveries="
                + logFailedDeliveries + ", token=<redacted>, signingToken=<redacted>, customWebhookTemplate="
                + customWebhookTemplate + ", branchFilterStrategy=" + branchFilterStrategy + ", duoFlowCallbackEnabled="
                + duoFlowCallbackEnabled + ", urlVariables=" + urlVariables + ", customHeaders=" + customHeaders + "]";
    }
}

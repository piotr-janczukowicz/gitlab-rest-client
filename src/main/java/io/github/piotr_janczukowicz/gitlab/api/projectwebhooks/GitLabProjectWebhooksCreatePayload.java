package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWebhooksCreatePayload(
        String url,
        @Nullable String name,
        @Nullable String description,
        @Nullable Boolean pushEvents,
        @Nullable Boolean issuesEvents,
        @Nullable Boolean confidentialIssuesEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean noteEvents,
        @Nullable Boolean confidentialNoteEvents,
        @Nullable Boolean jobEvents,
        @Nullable Boolean pipelineEvents,
        @Nullable Boolean wikiPageEvents,
        @Nullable Boolean deploymentEvents,
        @Nullable Boolean featureFlagEvents,
        @Nullable Boolean releasesEvents,
        @Nullable Boolean milestoneEvents,
        @Nullable Boolean emojiEvents,
        @Nullable Boolean resourceAccessTokenEvents,
        @Nullable Boolean resourceDeployTokenEvents,
        @Nullable Boolean enableSslVerification,
        @Nullable Boolean logSuccessfulDeliveries,
        @Nullable Boolean logFailedDeliveries,
        @Nullable String token,
        @Nullable String signingToken,
        @Nullable String pushEventsBranchFilter,
        @Nullable String customWebhookTemplate,
        @Nullable GitLabProjectWebhooksCreateBranchFilterStrategy branchFilterStrategy,
        @Nullable Boolean vulnerabilityEvents,
        @Nullable Boolean duoFlowCallbackEnabled,
        @Nullable List<GitLabProjectWebhooksCreateUrlVariable> urlVariables,
        @Nullable List<GitLabProjectWebhooksCreateCustomHeader> customHeaders) {
    public GitLabProjectWebhooksCreatePayload {
        requireNonNull(url, "url");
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
        return "GitLabProjectWebhooksCreatePayload[url=" + url + ", name=" + name + ", description=" + description
                + ", pushEvents=" + pushEvents + ", issuesEvents=" + issuesEvents + ", confidentialIssuesEvents="
                + confidentialIssuesEvents + ", mergeRequestsEvents=" + mergeRequestsEvents + ", tagPushEvents="
                + tagPushEvents + ", noteEvents=" + noteEvents + ", confidentialNoteEvents=" + confidentialNoteEvents
                + ", jobEvents=" + jobEvents + ", pipelineEvents=" + pipelineEvents + ", wikiPageEvents="
                + wikiPageEvents + ", deploymentEvents=" + deploymentEvents + ", featureFlagEvents=" + featureFlagEvents
                + ", releasesEvents=" + releasesEvents + ", milestoneEvents=" + milestoneEvents + ", emojiEvents="
                + emojiEvents + ", resourceAccessTokenEvents=" + resourceAccessTokenEvents
                + ", resourceDeployTokenEvents=" + resourceDeployTokenEvents + ", enableSslVerification="
                + enableSslVerification + ", logSuccessfulDeliveries=" + logSuccessfulDeliveries
                + ", logFailedDeliveries=" + logFailedDeliveries
                + ", token=<redacted>, signingToken=<redacted>, pushEventsBranchFilter=" + pushEventsBranchFilter
                + ", customWebhookTemplate=" + customWebhookTemplate + ", branchFilterStrategy=" + branchFilterStrategy
                + ", vulnerabilityEvents=" + vulnerabilityEvents + ", duoFlowCallbackEnabled=" + duoFlowCallbackEnabled
                + ", urlVariables=" + urlVariables + ", customHeaders=" + customHeaders + "]";
    }
}

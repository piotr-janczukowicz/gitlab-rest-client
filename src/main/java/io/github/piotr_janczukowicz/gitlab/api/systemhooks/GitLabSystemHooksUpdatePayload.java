package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSystemHooksUpdatePayload(
        @Nullable String url,
        @Nullable String name,
        @Nullable String description,
        @Nullable String token,
        @Nullable String signingToken,
        @Nullable Boolean pushEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean repositoryUpdateEvents,
        @Nullable Boolean enableSslVerification,
        @Nullable Boolean logSuccessfulDeliveries,
        @Nullable Boolean logFailedDeliveries,
        @Nullable String pushEventsBranchFilter,
        @Nullable GitLabSystemHooksUpdateBranchFilterStrategy branchFilterStrategy,
        @Nullable String customWebhookTemplate,
        @Nullable List<GitLabSystemHooksUpdateUrlVariable> urlVariables,
        @Nullable List<GitLabSystemHooksUpdateCustomHeader> customHeaders) {
    public GitLabSystemHooksUpdatePayload {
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
        return "GitLabSystemHooksUpdatePayload[url=" + url + ", name=" + name + ", description=" + description
                + ", token=<redacted>, signingToken=<redacted>, pushEvents=" + pushEvents + ", tagPushEvents="
                + tagPushEvents + ", mergeRequestsEvents=" + mergeRequestsEvents + ", repositoryUpdateEvents="
                + repositoryUpdateEvents + ", enableSslVerification=" + enableSslVerification
                + ", logSuccessfulDeliveries=" + logSuccessfulDeliveries + ", logFailedDeliveries="
                + logFailedDeliveries + ", pushEventsBranchFilter=" + pushEventsBranchFilter + ", branchFilterStrategy="
                + branchFilterStrategy + ", customWebhookTemplate=" + customWebhookTemplate + ", urlVariables="
                + urlVariables + ", customHeaders=" + customHeaders + "]";
    }
}

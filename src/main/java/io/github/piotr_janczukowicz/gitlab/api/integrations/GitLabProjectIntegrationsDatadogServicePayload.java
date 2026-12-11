package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsDatadogServicePayload(
        @Nullable String datadogSite,
        @Nullable String apiUrl,
        String apiKey,
        @Nullable Boolean datadogCiVisibility,
        @Nullable Boolean archiveTraceEvents,
        @Nullable Boolean datadogExcludePipelineVariables,
        @Nullable String datadogService,
        @Nullable String datadogEnv,
        @Nullable String datadogTags,
        @Nullable Boolean pipelineEvents,
        @Nullable Boolean buildEvents,
        @Nullable Boolean pushEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean noteEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean subgroupEvents,
        @Nullable Boolean projectEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsDatadogServicePayload {
        requireNonNull(apiKey, "apiKey");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code apiKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsDatadogServicePayload[datadogSite=" + datadogSite + ", apiUrl=" + apiUrl
                + ", apiKey=<redacted>, datadogCiVisibility=" + datadogCiVisibility + ", archiveTraceEvents="
                + archiveTraceEvents + ", datadogExcludePipelineVariables=" + datadogExcludePipelineVariables
                + ", datadogService=" + datadogService + ", datadogEnv=" + datadogEnv + ", datadogTags=" + datadogTags
                + ", pipelineEvents=" + pipelineEvents + ", buildEvents=" + buildEvents + ", pushEvents=" + pushEvents
                + ", mergeRequestsEvents=" + mergeRequestsEvents + ", noteEvents=" + noteEvents + ", tagPushEvents="
                + tagPushEvents + ", subgroupEvents=" + subgroupEvents + ", projectEvents=" + projectEvents
                + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}

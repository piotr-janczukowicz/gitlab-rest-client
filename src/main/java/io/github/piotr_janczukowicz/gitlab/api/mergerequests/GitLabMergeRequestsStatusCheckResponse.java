package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequest;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMergeRequestsStatusCheckResponse(
        @Nullable Long id,
        @Nullable GitLabMergeRequest mergeRequest,
        @Nullable GitLabMergeRequestsStatusCheckResponseExternalStatusCheck externalStatusCheck) {}

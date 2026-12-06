package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMergeRequestDependency(
        @Nullable Long id,
        @Nullable GitLabMergeRequestBasic blockingMergeRequest,
        @Nullable GitLabMergeRequestBasic blockedMergeRequest,
        @Nullable Long projectId) {}

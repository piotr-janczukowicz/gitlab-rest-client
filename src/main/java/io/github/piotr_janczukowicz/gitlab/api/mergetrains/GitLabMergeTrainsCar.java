package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiPipelineBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMergeTrainsCar(
        @Nullable Long id,
        @Nullable GitLabMergeRequestSimple mergeRequest,
        @Nullable GitLabUserBasic user,
        @Nullable GitLabCiPipelineBasic pipeline,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String targetBranch,
        @Nullable GitLabMergeTrainsCarStatus status,
        @Nullable Instant mergedAt,
        @Nullable Integer duration) {}

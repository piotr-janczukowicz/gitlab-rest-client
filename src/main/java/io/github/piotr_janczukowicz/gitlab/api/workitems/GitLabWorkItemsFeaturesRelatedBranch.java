package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDetailedStatusEntity;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesRelatedBranch(
        @Nullable String name,
        @Nullable String comparePath,
        @Nullable GitLabDetailedStatusEntity pipelineStatus) {}

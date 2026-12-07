package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesClosingMergeRequest(
        @Nullable Long id,
        @Nullable Boolean fromMrDescription,
        @Nullable GitLabMergeRequestBasic mergeRequest) {}

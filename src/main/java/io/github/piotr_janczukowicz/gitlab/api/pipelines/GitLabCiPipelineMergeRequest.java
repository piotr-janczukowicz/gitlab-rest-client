package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiPipelineMergeRequest(
        @Nullable Long iid,
        @Nullable String title,
        @Nullable String webUrl) {}

package io.github.piotr_janczukowicz.gitlab.api.epiclinks;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabLinkedEpic(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable String title,
        @Nullable Long groupId,
        @Nullable Long parentId,
        @Nullable Boolean hasChildren,
        @Nullable Boolean hasIssues,
        @Nullable String reference,
        @Nullable String url,
        @Nullable String relationUrl) {}

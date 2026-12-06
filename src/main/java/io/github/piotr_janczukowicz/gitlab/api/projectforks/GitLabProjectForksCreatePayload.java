package io.github.piotr_janczukowicz.gitlab.api.projectforks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectForksCreatePayload(
        @Deprecated @Nullable String namespace,
        @Nullable Long namespaceId,
        @Nullable String namespacePath,
        @Nullable String path,
        @Nullable String name,
        @Nullable String description,
        @Nullable GitLabVisibility visibility,
        @Nullable Boolean mrDefaultTargetSelf,
        @Nullable String branches) {}

package io.github.piotr_janczukowicz.gitlab.api.protectedtags;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccess;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProtectedTag(
        @Nullable String name, @Nullable List<GitLabProtectedRefAccess> createAccessLevels) {}

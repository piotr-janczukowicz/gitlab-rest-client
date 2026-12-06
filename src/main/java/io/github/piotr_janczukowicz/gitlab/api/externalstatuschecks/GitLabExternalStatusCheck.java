package io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedBranch;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabExternalStatusCheck(
        @Nullable Long id,
        @Nullable String name,
        @Nullable Long projectId,
        @Nullable String externalUrl,
        @Nullable List<GitLabProtectedBranch> protectedBranches,
        @Nullable Boolean hmac) {}

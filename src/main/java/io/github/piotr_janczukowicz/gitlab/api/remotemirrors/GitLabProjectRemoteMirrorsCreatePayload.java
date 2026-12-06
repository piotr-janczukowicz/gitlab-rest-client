package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRemoteMirrorsCreatePayload(
        String url,
        @Nullable Boolean enabled,
        @Nullable GitLabRemoteMirrorAuthMethod authMethod,
        @Nullable Boolean keepDivergentRefs,
        @Nullable Boolean onlyProtectedBranches,
        @Nullable String mirrorBranchRegex,
        @Nullable List<String> hostKeys) {
    public GitLabProjectRemoteMirrorsCreatePayload {
        requireNonNull(url, "url");
        hostKeys = ListUtils.copy(hostKeys);
        if (onlyProtectedBranches != null && mirrorBranchRegex != null) {
            throw new IllegalArgumentException("onlyProtectedBranches and mirrorBranchRegex must not both be given");
        }
    }
}

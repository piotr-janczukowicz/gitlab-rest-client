package io.github.piotr_janczukowicz.gitlab.api.remotemirrors;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectRemoteMirrorsUpdatePayload(
        @Nullable Boolean enabled,
        @Nullable GitLabRemoteMirrorAuthMethod authMethod,
        @Nullable Boolean keepDivergentRefs,
        @Nullable Boolean onlyProtectedBranches,
        @Nullable String mirrorBranchRegex,
        @Nullable List<String> hostKeys) {
    public GitLabProjectRemoteMirrorsUpdatePayload {
        hostKeys = ListUtils.copy(hostKeys);
        if (onlyProtectedBranches != null && mirrorBranchRegex != null) {
            throw new IllegalArgumentException("onlyProtectedBranches and mirrorBranchRegex must not both be given");
        }
    }
}

package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProtectedBranch(
        @Nullable Long id,
        @Nullable String name,
        @Nullable List<GitLabProtectedRefAccess> pushAccessLevels,
        @Nullable List<GitLabProtectedRefAccess> mergeAccessLevels,
        @Nullable Boolean allowForcePush,
        @Nullable List<GitLabProtectedRefAccess> unprotectAccessLevels,
        @Nullable Boolean codeOwnerApprovalRequired,
        @Nullable Boolean inherited) {}

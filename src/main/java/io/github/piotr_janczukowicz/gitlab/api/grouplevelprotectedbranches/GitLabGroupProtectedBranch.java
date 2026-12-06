package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccess;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupProtectedBranch(
        @Nullable Long id,
        @Nullable String name,
        @Nullable List<GitLabProtectedRefAccess> pushAccessLevels,
        @Nullable List<GitLabProtectedRefAccess> mergeAccessLevels,
        @Nullable Boolean allowForcePush,
        @Nullable List<GitLabProtectedRefAccess> unprotectAccessLevels,
        @Nullable Boolean codeOwnerApprovalRequired) {}

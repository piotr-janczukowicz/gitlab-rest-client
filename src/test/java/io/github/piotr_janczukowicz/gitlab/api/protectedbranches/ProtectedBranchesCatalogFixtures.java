package io.github.piotr_janczukowicz.gitlab.api.protectedbranches;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccessLevel;
import java.util.List;
import java.util.Map;

public final class ProtectedBranchesCatalogFixtures {

    private ProtectedBranchesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectProtectedBranchesCreatePayload projectProtectedBranchesCreatePayload() {
        return GitLabProjectProtectedBranchesCreatePayloadBuilder.builder()
                .name("main")
                .pushAccessLevel(GitLabProtectedRefAccessLevel.NO_ACCESS)
                .mergeAccessLevel(GitLabProtectedRefAccessLevel.NO_ACCESS)
                .allowForcePush(true)
                .allowedToPush(List.of(Map.of("key", "value")))
                .unprotectAccessLevel(GitLabProjectProtectedBranchesCreateUnprotectAccessLevel.DEVELOPER)
                .allowedToMerge(List.of(Map.of("key", "value")))
                .allowedToUnprotect(List.of(Map.of("key", "value")))
                .codeOwnerApprovalRequired(true)
                .build();
    }

    public static GitLabProjectProtectedBranchesListFilter projectProtectedBranchesListFilter() {
        return GitLabProjectProtectedBranchesListFilterBuilder.builder()
                .search("search")
                .build();
    }

    public static GitLabProjectProtectedBranchesUpdatePayload projectProtectedBranchesUpdatePayload() {
        return GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder()
                .allowForcePush(true)
                .allowedToPush(List.of(Map.of("key", "value")))
                .unprotectAccessLevel(GitLabProjectProtectedBranchesUpdateUnprotectAccessLevel.DEVELOPER)
                .allowedToMerge(List.of(Map.of("key", "value")))
                .allowedToUnprotect(List.of(Map.of("key", "value")))
                .codeOwnerApprovalRequired(true)
                .build();
    }
}

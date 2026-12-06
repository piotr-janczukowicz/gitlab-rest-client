package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccessLevel;
import java.util.List;
import java.util.Map;

public final class GroupLevelProtectedBranchesCatalogFixtures {

    private GroupLevelProtectedBranchesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupLevelProtectedBranchesCreatePayload groupLevelProtectedBranchesCreatePayload() {
        return GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder()
                .name("main")
                .pushAccessLevel(GitLabProtectedRefAccessLevel.NO_ACCESS)
                .mergeAccessLevel(GitLabProtectedRefAccessLevel.NO_ACCESS)
                .allowForcePush(true)
                .unprotectAccessLevel(GitLabGroupLevelProtectedBranchesCreateUnprotectAccessLevel.DEVELOPER)
                .allowedToPush(List.of(Map.of("key", "value")))
                .allowedToMerge(List.of(Map.of("key", "value")))
                .allowedToUnprotect(List.of(Map.of("key", "value")))
                .codeOwnerApprovalRequired(true)
                .build();
    }

    public static GitLabGroupLevelProtectedBranchesListFilter groupLevelProtectedBranchesListFilter() {
        return GitLabGroupLevelProtectedBranchesListFilterBuilder.builder()
                .search("search")
                .build();
    }

    public static GitLabGroupLevelProtectedBranchesUpdatePayload groupLevelProtectedBranchesUpdatePayload() {
        return GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder.builder()
                .allowForcePush(true)
                .unprotectAccessLevel(GitLabGroupLevelProtectedBranchesUpdateUnprotectAccessLevel.DEVELOPER)
                .allowedToPush(List.of(Map.of("key", "value")))
                .allowedToMerge(List.of(Map.of("key", "value")))
                .allowedToUnprotect(List.of(Map.of("key", "value")))
                .codeOwnerApprovalRequired(true)
                .build();
    }

    public static GitLabGroupProtectedBranch groupProtectedBranch() {
        return GitLabGroupProtectedBranchBuilder.builder()
                .id(3_000_000_000L)
                .name("main")
                .pushAccessLevels(List.of(CommonCatalogFixtures.protectedRefAccess()))
                .mergeAccessLevels(List.of(CommonCatalogFixtures.protectedRefAccess()))
                .allowForcePush(true)
                .unprotectAccessLevels(List.of(CommonCatalogFixtures.protectedRefAccess()))
                .codeOwnerApprovalRequired(true)
                .build();
    }
}

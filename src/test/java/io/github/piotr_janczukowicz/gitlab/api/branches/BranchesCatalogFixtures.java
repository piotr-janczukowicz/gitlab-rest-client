package io.github.piotr_janczukowicz.gitlab.api.branches;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;

public final class BranchesCatalogFixtures {

    private BranchesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabBranch branch() {
        return GitLabBranchBuilder.builder()
                .name("master")
                .commit(CommonCatalogFixtures.commit())
                .merged(true)
                .isProtected(true)
                .developersCanPush(true)
                .developersCanMerge(true)
                .canPush(true)
                .isDefault(true)
                .webUrl("https://gitlab.example.com/Commit921/the-dude/-/tree/master")
                .build();
    }

    public static GitLabProjectBranchesCreatePayload projectBranchesCreatePayload() {
        return GitLabProjectBranchesCreatePayloadBuilder.builder()
                .branch("branch")
                .ref("ref")
                .skipCi(true)
                .build();
    }

    public static GitLabProjectBranchesListFilter projectBranchesListFilter() {
        return GitLabProjectBranchesListFilterBuilder.builder()
                .search("search")
                .regex("regex")
                .sort(GitLabProjectBranchesListSort.NAME_ASC)
                .pageToken("page_token")
                .build();
    }

    public static GitLabProjectBranchesProtectPayload projectBranchesProtectPayload() {
        return GitLabProjectBranchesProtectPayloadBuilder.builder()
                .developersCanPush(true)
                .developersCanMerge(true)
                .build();
    }
}

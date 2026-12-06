package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedbranches;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupLevelProtectedBranchesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupLevelProtectedBranchesCreatePayloadIsCopied() {
        final GitLabGroupLevelProtectedBranchesCreatePayload fixture =
                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesCreatePayload();

        assertThat(GitLabGroupLevelProtectedBranchesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLevelProtectedBranchesListFilterIsCopied() {
        final GitLabGroupLevelProtectedBranchesListFilter fixture =
                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesListFilter();

        assertThat(GitLabGroupLevelProtectedBranchesListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupLevelProtectedBranchesUpdatePayloadIsCopied() {
        final GitLabGroupLevelProtectedBranchesUpdatePayload fixture =
                GroupLevelProtectedBranchesCatalogFixtures.groupLevelProtectedBranchesUpdatePayload();

        assertThat(GitLabGroupLevelProtectedBranchesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupProtectedBranchIsCopied() {
        final GitLabGroupProtectedBranch fixture = GroupLevelProtectedBranchesCatalogFixtures.groupProtectedBranch();

        assertThat(GitLabGroupProtectedBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}

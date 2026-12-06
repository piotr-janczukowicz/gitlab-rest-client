package io.github.piotr_janczukowicz.gitlab.api.branches;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BranchesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBranchIsCopied() {
        final GitLabBranch fixture = BranchesCatalogFixtures.branch();

        assertThat(GitLabBranchBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBranchesCreatePayloadIsCopied() {
        final GitLabProjectBranchesCreatePayload fixture = BranchesCatalogFixtures.projectBranchesCreatePayload();

        assertThat(GitLabProjectBranchesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBranchesListFilterIsCopied() {
        final GitLabProjectBranchesListFilter fixture = BranchesCatalogFixtures.projectBranchesListFilter();

        assertThat(GitLabProjectBranchesListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectBranchesProtectPayloadIsCopied() {
        final GitLabProjectBranchesProtectPayload fixture = BranchesCatalogFixtures.projectBranchesProtectPayload();

        assertThat(GitLabProjectBranchesProtectPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}

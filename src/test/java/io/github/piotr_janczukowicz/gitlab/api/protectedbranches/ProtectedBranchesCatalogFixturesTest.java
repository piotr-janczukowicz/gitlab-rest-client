package io.github.piotr_janczukowicz.gitlab.api.protectedbranches;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProtectedBranchesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedBranchesCreatePayloadIsCopied() {
        final GitLabProjectProtectedBranchesCreatePayload fixture =
                ProtectedBranchesCatalogFixtures.projectProtectedBranchesCreatePayload();

        assertThat(GitLabProjectProtectedBranchesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedBranchesListFilterIsCopied() {
        final GitLabProjectProtectedBranchesListFilter fixture =
                ProtectedBranchesCatalogFixtures.projectProtectedBranchesListFilter();

        assertThat(GitLabProjectProtectedBranchesListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectProtectedBranchesUpdatePayloadIsCopied() {
        final GitLabProjectProtectedBranchesUpdatePayload fixture =
                ProtectedBranchesCatalogFixtures.projectProtectedBranchesUpdatePayload();

        assertThat(GitLabProjectProtectedBranchesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}

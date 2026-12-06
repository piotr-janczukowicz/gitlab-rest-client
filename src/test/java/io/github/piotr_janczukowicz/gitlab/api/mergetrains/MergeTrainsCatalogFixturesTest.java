package io.github.piotr_janczukowicz.gitlab.api.mergetrains;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MergeTrainsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestSimpleIsCopied() {
        final GitLabMergeRequestSimple fixture = MergeTrainsCatalogFixtures.mergeRequestSimple();

        assertThat(GitLabMergeRequestSimpleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeTrainsCarIsCopied() {
        final GitLabMergeTrainsCar fixture = MergeTrainsCatalogFixtures.mergeTrainsCar();

        assertThat(GitLabMergeTrainsCarBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeTrainsCreateMergeRequestPayloadIsCopied() {
        final GitLabProjectMergeTrainsCreateMergeRequestPayload fixture =
                MergeTrainsCatalogFixtures.projectMergeTrainsCreateMergeRequestPayload();

        assertThat(GitLabProjectMergeTrainsCreateMergeRequestPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeTrainsListByTargetBranchFilterIsCopied() {
        final GitLabProjectMergeTrainsListByTargetBranchFilter fixture =
                MergeTrainsCatalogFixtures.projectMergeTrainsListByTargetBranchFilter();

        assertThat(GitLabProjectMergeTrainsListByTargetBranchFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeTrainsListFilterIsCopied() {
        final GitLabProjectMergeTrainsListFilter fixture = MergeTrainsCatalogFixtures.projectMergeTrainsListFilter();

        assertThat(GitLabProjectMergeTrainsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}

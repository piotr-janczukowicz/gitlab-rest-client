package io.github.piotr_janczukowicz.gitlab.api.mergerequestcontextcommits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MergeRequestContextCommitsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCommitWithLinkIsCopied() {
        final GitLabCommitWithLink fixture = MergeRequestContextCommitsCatalogFixtures.commitWithLink();

        assertThat(GitLabCommitWithLinkBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestContextCommitsCreatePayloadIsCopied() {
        final GitLabProjectMergeRequestContextCommitsCreatePayload fixture =
                MergeRequestContextCommitsCatalogFixtures.projectMergeRequestContextCommitsCreatePayload();

        assertThat(GitLabProjectMergeRequestContextCommitsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectMergeRequestContextCommitsDeleteFilterIsCopied() {
        final GitLabProjectMergeRequestContextCommitsDeleteFilter fixture =
                MergeRequestContextCommitsCatalogFixtures.projectMergeRequestContextCommitsDeleteFilter();

        assertThat(GitLabProjectMergeRequestContextCommitsDeleteFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenUserPathIsCopied() {
        final GitLabUserPath fixture = MergeRequestContextCommitsCatalogFixtures.userPath();

        assertThat(GitLabUserPathBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}

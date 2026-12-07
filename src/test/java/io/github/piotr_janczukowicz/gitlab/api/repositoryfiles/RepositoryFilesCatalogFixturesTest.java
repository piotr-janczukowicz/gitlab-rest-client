package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RepositoryFilesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBlameRangeIsCopied() {
        final GitLabBlameRange fixture = RepositoryFilesCatalogFixtures.blameRange();

        assertThat(GitLabBlameRangeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBlameRangeCommitIsCopied() {
        final GitLabBlameRangeCommit fixture = RepositoryFilesCatalogFixtures.blameRangeCommit();

        assertThat(GitLabBlameRangeCommitBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesCreatePayloadIsCopied() {
        final GitLabProjectRepositoryFilesCreatePayload fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesCreatePayload();

        assertThat(GitLabProjectRepositoryFilesCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesCreateResponseIsCopied() {
        final GitLabProjectRepositoryFilesCreateResponse fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesCreateResponse();

        assertThat(GitLabProjectRepositoryFilesCreateResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesDeleteFilterIsCopied() {
        final GitLabProjectRepositoryFilesDeleteFilter fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesDeleteFilter();

        assertThat(GitLabProjectRepositoryFilesDeleteFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesGetFilterIsCopied() {
        final GitLabProjectRepositoryFilesGetFilter fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesGetFilter();

        assertThat(GitLabProjectRepositoryFilesGetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesGetRawFilterIsCopied() {
        final GitLabProjectRepositoryFilesGetRawFilter fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesGetRawFilter();

        assertThat(GitLabProjectRepositoryFilesGetRawFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesGetResponseIsCopied() {
        final GitLabProjectRepositoryFilesGetResponse fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesGetResponse();

        assertThat(GitLabProjectRepositoryFilesGetResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesHeadBlameFilterIsCopied() {
        final GitLabProjectRepositoryFilesHeadBlameFilter fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesHeadBlameFilter();

        assertThat(GitLabProjectRepositoryFilesHeadBlameFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesHeadFilterIsCopied() {
        final GitLabProjectRepositoryFilesHeadFilter fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesHeadFilter();

        assertThat(GitLabProjectRepositoryFilesHeadFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesListBlameFilterIsCopied() {
        final GitLabProjectRepositoryFilesListBlameFilter fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesListBlameFilter();

        assertThat(GitLabProjectRepositoryFilesListBlameFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesUpdatePayloadIsCopied() {
        final GitLabProjectRepositoryFilesUpdatePayload fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesUpdatePayload();

        assertThat(GitLabProjectRepositoryFilesUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectRepositoryFilesUpdateResponseIsCopied() {
        final GitLabProjectRepositoryFilesUpdateResponse fixture =
                RepositoryFilesCatalogFixtures.projectRepositoryFilesUpdateResponse();

        assertThat(GitLabProjectRepositoryFilesUpdateResponseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}

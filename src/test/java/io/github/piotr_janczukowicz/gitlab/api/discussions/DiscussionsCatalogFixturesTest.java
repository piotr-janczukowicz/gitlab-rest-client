package io.github.piotr_janczukowicz.gitlab.api.discussions;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DiscussionsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDiscussionIsCopied() {
        final GitLabDiscussion fixture = DiscussionsCatalogFixtures.discussion();

        assertThat(GitLabDiscussionBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDiscussionsCreatePayloadIsCopied() {
        final GitLabGroupDiscussionsCreatePayload fixture = DiscussionsCatalogFixtures.groupDiscussionsCreatePayload();

        assertThat(GitLabGroupDiscussionsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDiscussionsUpdatePayloadIsCopied() {
        final GitLabGroupDiscussionsUpdatePayload fixture = DiscussionsCatalogFixtures.groupDiscussionsUpdatePayload();

        assertThat(GitLabGroupDiscussionsUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitDiscussionCreatePayloadIsCopied() {
        final GitLabProjectCommitDiscussionCreatePayload fixture =
                DiscussionsCatalogFixtures.projectCommitDiscussionCreatePayload();

        assertThat(GitLabProjectCommitDiscussionCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitDiscussionCreatePositionIsCopied() {
        final GitLabProjectCommitDiscussionCreatePosition fixture =
                DiscussionsCatalogFixtures.projectCommitDiscussionCreatePosition();

        assertThat(GitLabProjectCommitDiscussionCreatePositionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitDiscussionCreatePositionLineRangeIsCopied() {
        final GitLabProjectCommitDiscussionCreatePositionLineRange fixture =
                DiscussionsCatalogFixtures.projectCommitDiscussionCreatePositionLineRange();

        assertThat(GitLabProjectCommitDiscussionCreatePositionLineRangeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitDiscussionCreatePositionLineRangeEndIsCopied() {
        final GitLabProjectCommitDiscussionCreatePositionLineRangeEnd fixture =
                DiscussionsCatalogFixtures.projectCommitDiscussionCreatePositionLineRangeEnd();

        assertThat(GitLabProjectCommitDiscussionCreatePositionLineRangeEndBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitDiscussionCreatePositionLineRangeStartIsCopied() {
        final GitLabProjectCommitDiscussionCreatePositionLineRangeStart fixture =
                DiscussionsCatalogFixtures.projectCommitDiscussionCreatePositionLineRangeStart();

        assertThat(GitLabProjectCommitDiscussionCreatePositionLineRangeStartBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsCreateIssuesDiscussionsPayloadIsCopied() {
        final GitLabProjectDiscussionsCreateIssuesDiscussionsPayload fixture =
                DiscussionsCatalogFixtures.projectDiscussionsCreateIssuesDiscussionsPayload();

        assertThat(GitLabProjectDiscussionsCreateIssuesDiscussionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayloadIsCopied() {
        final GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload fixture =
                DiscussionsCatalogFixtures.projectDiscussionsCreateRepositoryCommitsDiscussionsNotePayload();

        assertThat(GitLabProjectDiscussionsCreateRepositoryCommitsDiscussionsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsCreateRequestsDiscussionsPayloadIsCopied() {
        final GitLabProjectDiscussionsCreateRequestsDiscussionsPayload fixture =
                DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPayload();

        assertThat(GitLabProjectDiscussionsCreateRequestsDiscussionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsCreateRequestsDiscussionsPositionIsCopied() {
        final GitLabProjectDiscussionsCreateRequestsDiscussionsPosition fixture =
                DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPosition();

        assertThat(GitLabProjectDiscussionsCreateRequestsDiscussionsPositionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeIsCopied() {
        final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRange fixture =
                DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPositionLineRange();

        assertThat(GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndIsCopied() {
        final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEnd fixture =
                DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPositionLineRangeEnd();

        assertThat(GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeEndBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartIsCopied() {
        final GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStart fixture =
                DiscussionsCatalogFixtures.projectDiscussionsCreateRequestsDiscussionsPositionLineRangeStart();

        assertThat(GitLabProjectDiscussionsCreateRequestsDiscussionsPositionLineRangeStartBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsCreateSnippetsDiscussionsPayloadIsCopied() {
        final GitLabProjectDiscussionsCreateSnippetsDiscussionsPayload fixture =
                DiscussionsCatalogFixtures.projectDiscussionsCreateSnippetsDiscussionsPayload();

        assertThat(GitLabProjectDiscussionsCreateSnippetsDiscussionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsUpdateIssuesDiscussionsPayloadIsCopied() {
        final GitLabProjectDiscussionsUpdateIssuesDiscussionsPayload fixture =
                DiscussionsCatalogFixtures.projectDiscussionsUpdateIssuesDiscussionsPayload();

        assertThat(GitLabProjectDiscussionsUpdateIssuesDiscussionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayloadIsCopied() {
        final GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload fixture =
                DiscussionsCatalogFixtures.projectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayload();

        assertThat(GitLabProjectDiscussionsUpdateRepositoryCommitsDiscussionsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDiscussionsUpdateRequestsDiscussionsPayloadIsCopied() {
        final GitLabProjectDiscussionsUpdateRequestsDiscussionsPayload fixture =
                DiscussionsCatalogFixtures.projectDiscussionsUpdateRequestsDiscussionsPayload();

        assertThat(GitLabProjectDiscussionsUpdateRequestsDiscussionsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}

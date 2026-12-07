package io.github.piotr_janczukowicz.gitlab.api.commits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class CommitsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBasicRefIsCopied() {
        final GitLabBasicRef fixture = CommitsCatalogFixtures.basicRef();

        assertThat(GitLabBasicRefBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitNoteIsCopied() {
        final GitLabCommitNote fixture = CommitsCatalogFixtures.commitNote();

        assertThat(GitLabCommitNoteBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitSequenceIsCopied() {
        final GitLabCommitSequence fixture = CommitsCatalogFixtures.commitSequence();

        assertThat(GitLabCommitSequenceBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitSignatureIsCopied() {
        final GitLabCommitSignature fixture = CommitsCatalogFixtures.commitSignature();

        assertThat(GitLabCommitSignatureBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCommitStatusIsCopied() {
        final GitLabCommitStatus fixture = CommitsCatalogFixtures.commitStatus();

        assertThat(GitLabCommitStatusBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsCherryPickPayloadIsCopied() {
        final GitLabProjectCommitsCherryPickPayload fixture = CommitsCatalogFixtures.projectCommitsCherryPickPayload();

        assertThat(GitLabProjectCommitsCherryPickPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsCreateCommentPayloadIsCopied() {
        final GitLabProjectCommitsCreateCommentPayload fixture =
                CommitsCatalogFixtures.projectCommitsCreateCommentPayload();

        assertThat(GitLabProjectCommitsCreateCommentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsCreateCommitsActionIsCopied() {
        final GitLabProjectCommitsCreateCommitsAction fixture =
                CommitsCatalogFixtures.projectCommitsCreateCommitsAction();

        assertThat(GitLabProjectCommitsCreateCommitsActionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsCreateCommitsPayloadIsCopied() {
        final GitLabProjectCommitsCreateCommitsPayload fixture =
                CommitsCatalogFixtures.projectCommitsCreateCommitsPayload();

        assertThat(GitLabProjectCommitsCreateCommitsPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsCreatePayloadIsCopied() {
        final GitLabProjectCommitsCreatePayload fixture = CommitsCatalogFixtures.projectCommitsCreatePayload();

        assertThat(GitLabProjectCommitsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsGetFilterIsCopied() {
        final GitLabProjectCommitsGetFilter fixture = CommitsCatalogFixtures.projectCommitsGetFilter();

        assertThat(GitLabProjectCommitsGetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsGetSequenceFilterIsCopied() {
        final GitLabProjectCommitsGetSequenceFilter fixture = CommitsCatalogFixtures.projectCommitsGetSequenceFilter();

        assertThat(GitLabProjectCommitsGetSequenceFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsListDiffFilterIsCopied() {
        final GitLabProjectCommitsListDiffFilter fixture = CommitsCatalogFixtures.projectCommitsListDiffFilter();

        assertThat(GitLabProjectCommitsListDiffFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsListFilterIsCopied() {
        final GitLabProjectCommitsListFilter fixture = CommitsCatalogFixtures.projectCommitsListFilter();

        assertThat(GitLabProjectCommitsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsListMergeRequestsFilterIsCopied() {
        final GitLabProjectCommitsListMergeRequestsFilter fixture =
                CommitsCatalogFixtures.projectCommitsListMergeRequestsFilter();

        assertThat(GitLabProjectCommitsListMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsListRefsFilterIsCopied() {
        final GitLabProjectCommitsListRefsFilter fixture = CommitsCatalogFixtures.projectCommitsListRefsFilter();

        assertThat(GitLabProjectCommitsListRefsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsListStatusesFilterIsCopied() {
        final GitLabProjectCommitsListStatusesFilter fixture =
                CommitsCatalogFixtures.projectCommitsListStatusesFilter();

        assertThat(GitLabProjectCommitsListStatusesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectCommitsRevertPayloadIsCopied() {
        final GitLabProjectCommitsRevertPayload fixture = CommitsCatalogFixtures.projectCommitsRevertPayload();

        assertThat(GitLabProjectCommitsRevertPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}

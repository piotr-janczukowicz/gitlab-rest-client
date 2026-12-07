package io.github.piotr_janczukowicz.gitlab.api.commits;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class CommitsCatalogFixtures {

    private CommitsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabBasicRef basicRef() {
        return GitLabBasicRefBuilder.builder().type("tag").name("v1.1.0").build();
    }

    public static GitLabCommitNote commitNote() {
        return GitLabCommitNoteBuilder.builder()
                .note("this doc is really nice")
                .path("README.md")
                .line(1)
                .lineType("new")
                .author(CommonCatalogFixtures.userBasic())
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabCommitSequence commitSequence() {
        return GitLabCommitSequenceBuilder.builder().count(1).build();
    }

    public static GitLabCommitSignature commitSignature() {
        return GitLabCommitSignatureBuilder.builder()
                .signatureType("PGP")
                .signature(Map.of("key", "value"))
                .commitSource("gitaly")
                .build();
    }

    public static GitLabCommitStatus commitStatus() {
        return GitLabCommitStatusBuilder.builder()
                .id(3_000_000_000L)
                .sha("18f3e63d05582537db6d183d9d557be09e1f90c8")
                .ref("develop")
                .status("success")
                .name("default")
                .targetUrl("https://gitlab.example.com/janedoe/gitlab-foss/builds/91")
                .description("description")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .allowFailure(true)
                .coverage(1.5)
                .pipelineId(3_000_000_000L)
                .author(CommonCatalogFixtures.userBasic())
                .build();
    }

    public static GitLabProjectCommitsCherryPickPayload projectCommitsCherryPickPayload() {
        return GitLabProjectCommitsCherryPickPayloadBuilder.builder()
                .branch("master")
                .dryRun(true)
                .message("Initial commit")
                .build();
    }

    public static GitLabProjectCommitsCreateCommentPayload projectCommitsCreateCommentPayload() {
        return GitLabProjectCommitsCreateCommentPayloadBuilder.builder()
                .note("Nice code!")
                .path("doc/update/5.4-to-6.0.md")
                .line(1)
                .lineType(GitLabProjectCommitsCreateCommentLineType.NEW)
                .build();
    }

    public static GitLabProjectCommitsCreateCommitsAction projectCommitsCreateCommitsAction() {
        return GitLabProjectCommitsCreateCommitsActionBuilder.builder()
                .action(GitLabProjectCommitsCreateCommitsActionAction.CREATE)
                .filePath("file_path")
                .content("content")
                .encoding(GitLabProjectCommitsCreateCommitsActionEncoding.TEXT)
                .executeFilemode(true)
                .lastCommitId("last_commit_id")
                .previousPath("previous_path")
                .build();
    }

    public static GitLabProjectCommitsCreateCommitsPayload projectCommitsCreateCommitsPayload() {
        return GitLabProjectCommitsCreateCommitsPayloadBuilder.builder()
                .branch("branch")
                .commitMessage("commit_message")
                .actions(List.of(projectCommitsCreateCommitsAction()))
                .allowEmpty(true)
                .authorEmail("author_email")
                .authorName("author_name")
                .force(true)
                .startBranch("start_branch")
                .startProject(GitLabProjectCommitsCreateCommitsStartProject.of("text"))
                .stats(true)
                .build();
    }

    public static GitLabProjectCommitsCreatePayload projectCommitsCreatePayload() {
        return GitLabProjectCommitsCreatePayloadBuilder.builder()
                .state(GitLabProjectCommitsCreateState.PENDING)
                .ref("develop")
                .targetUrl("https://gitlab.example.com/janedoe/gitlab-foss/builds/91")
                .description("description")
                .name("coverage")
                .context("coverage")
                .coverage(1.5)
                .pipelineId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectCommitsGetFilter projectCommitsGetFilter() {
        return GitLabProjectCommitsGetFilterBuilder.builder().stats(true).build();
    }

    public static GitLabProjectCommitsGetSequenceFilter projectCommitsGetSequenceFilter() {
        return GitLabProjectCommitsGetSequenceFilterBuilder.builder()
                .firstParent(true)
                .build();
    }

    public static GitLabProjectCommitsListDiffFilter projectCommitsListDiffFilter() {
        return GitLabProjectCommitsListDiffFilterBuilder.builder().unidiff(true).build();
    }

    public static GitLabProjectCommitsListFilter projectCommitsListFilter() {
        return GitLabProjectCommitsListFilterBuilder.builder()
                .refName("ref_name")
                .since(Instant.parse("2026-01-01T00:00:00Z"))
                .until(Instant.parse("2026-01-01T00:00:00Z"))
                .path("path")
                .follow(true)
                .author("author")
                .all(true)
                .withStats(true)
                .firstParent(true)
                .order(GitLabProjectCommitsListOrder.DEFAULT)
                .trailers(true)
                .pageToken("page_token")
                .build();
    }

    public static GitLabProjectCommitsListMergeRequestsFilter projectCommitsListMergeRequestsFilter() {
        return GitLabProjectCommitsListMergeRequestsFilterBuilder.builder()
                .state("state")
                .build();
    }

    public static GitLabProjectCommitsListRefsFilter projectCommitsListRefsFilter() {
        return GitLabProjectCommitsListRefsFilterBuilder.builder()
                .type(GitLabProjectCommitsListRefsType.BRANCH)
                .build();
    }

    public static GitLabProjectCommitsListStatusesFilter projectCommitsListStatusesFilter() {
        return GitLabProjectCommitsListStatusesFilterBuilder.builder()
                .ref("ref")
                .stage("stage")
                .name("name")
                .pipelineId(3_000_000_000L)
                .all(true)
                .orderBy(GitLabProjectCommitsListStatusesOrderBy.ID)
                .sort(GitLabProjectCommitsListStatusesSort.ASC)
                .build();
    }

    public static GitLabProjectCommitsRevertPayload projectCommitsRevertPayload() {
        return GitLabProjectCommitsRevertPayloadBuilder.builder()
                .branch("master")
                .dryRun(true)
                .build();
    }
}

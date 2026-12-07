package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import java.time.OffsetDateTime;
import java.util.List;

public final class RepositoryFilesCatalogFixtures {

    private RepositoryFilesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabBlameRange blameRange() {
        return GitLabBlameRangeBuilder.builder()
                .commit(blameRangeCommit())
                .lines(List.of("lorem ipsum"))
                .build();
    }

    public static GitLabBlameRangeCommit blameRangeCommit() {
        return GitLabBlameRangeCommitBuilder.builder()
                .id("2695effb5807a22ff3d138d593fd856244e155e7")
                .parentIds(List.of("2a4b78934375d7f53875269ffd4f45fd83a84ebe"))
                .message("Initial commit")
                .authoredDate(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .authorName("John Smith")
                .authorEmail("john@example.com")
                .committedDate(OffsetDateTime.parse("2026-01-01T00:00:00Z"))
                .committerName("Jack Smith")
                .committerEmail("jack@example.com")
                .build();
    }

    public static GitLabProjectRepositoryFilesCreatePayload projectRepositoryFilesCreatePayload() {
        return GitLabProjectRepositoryFilesCreatePayloadBuilder.builder()
                .branch("branch")
                .commitMessage("commit_message")
                .content("content")
                .authorEmail("author_email")
                .authorName("author_name")
                .encoding(GitLabProjectRepositoryFilesCreateEncoding.TEXT)
                .executeFilemode(true)
                .startBranch("start_branch")
                .build();
    }

    public static GitLabProjectRepositoryFilesCreateResponse projectRepositoryFilesCreateResponse() {
        return GitLabProjectRepositoryFilesCreateResponseBuilder.builder()
                .filePath("file_path")
                .branch("branch")
                .build();
    }

    public static GitLabProjectRepositoryFilesDeleteFilter projectRepositoryFilesDeleteFilter() {
        return GitLabProjectRepositoryFilesDeleteFilterBuilder.builder()
                .branch("branch")
                .commitMessage("commit_message")
                .startBranch("start_branch")
                .authorEmail("author_email")
                .authorName("author_name")
                .lastCommitId("last_commit_id")
                .build();
    }

    public static GitLabProjectRepositoryFilesGetFilter projectRepositoryFilesGetFilter() {
        return GitLabProjectRepositoryFilesGetFilterBuilder.builder().ref("ref").build();
    }

    public static GitLabProjectRepositoryFilesGetRawFilter projectRepositoryFilesGetRawFilter() {
        return GitLabProjectRepositoryFilesGetRawFilterBuilder.builder()
                .ref("ref")
                .lfs(true)
                .build();
    }

    public static GitLabProjectRepositoryFilesGetResponse projectRepositoryFilesGetResponse() {
        return GitLabProjectRepositoryFilesGetResponseBuilder.builder()
                .fileName("file_name")
                .filePath("file_path")
                .size(3_000_000_000L)
                .encoding("encoding")
                .content("content")
                .contentSha256("content_sha256")
                .ref("ref")
                .blobId("blob_id")
                .commitId("commit_id")
                .lastCommitId("last_commit_id")
                .executeFilemode(true)
                .build();
    }

    public static GitLabProjectRepositoryFilesHeadBlameFilter projectRepositoryFilesHeadBlameFilter() {
        return GitLabProjectRepositoryFilesHeadBlameFilterBuilder.builder()
                .ref("ref")
                .build();
    }

    public static GitLabProjectRepositoryFilesHeadFilter projectRepositoryFilesHeadFilter() {
        return GitLabProjectRepositoryFilesHeadFilterBuilder.builder()
                .ref("ref")
                .build();
    }

    public static GitLabProjectRepositoryFilesListBlameFilter projectRepositoryFilesListBlameFilter() {
        return GitLabProjectRepositoryFilesListBlameFilterBuilder.builder()
                .ref("ref")
                .rangeStart(1)
                .rangeEnd(1)
                .build();
    }

    public static GitLabProjectRepositoryFilesUpdatePayload projectRepositoryFilesUpdatePayload() {
        return GitLabProjectRepositoryFilesUpdatePayloadBuilder.builder()
                .branch("branch")
                .commitMessage("commit_message")
                .content("content")
                .authorEmail("author_email")
                .authorName("author_name")
                .encoding(GitLabProjectRepositoryFilesUpdateEncoding.TEXT)
                .executeFilemode(true)
                .startBranch("start_branch")
                .lastCommitId("last_commit_id")
                .build();
    }

    public static GitLabProjectRepositoryFilesUpdateResponse projectRepositoryFilesUpdateResponse() {
        return GitLabProjectRepositoryFilesUpdateResponseBuilder.builder()
                .filePath("file_path")
                .branch("branch")
                .build();
    }
}

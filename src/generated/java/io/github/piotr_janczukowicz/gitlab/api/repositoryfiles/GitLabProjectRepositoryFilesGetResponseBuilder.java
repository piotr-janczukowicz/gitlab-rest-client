package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectRepositoryFilesGetResponseBuilder {

    private String fileName;
    private String filePath;
    private Long size;
    private String encoding;
    private String content;
    private String contentSha256;
    private String ref;
    private String blobId;
    private String commitId;
    private String lastCommitId;
    private Boolean executeFilemode;

    private GitLabProjectRepositoryFilesGetResponseBuilder() {}

    public static GitLabProjectRepositoryFilesGetResponseBuilder builder() {
        return new GitLabProjectRepositoryFilesGetResponseBuilder();
    }

    public static GitLabProjectRepositoryFilesGetResponseBuilder builder(final GitLabProjectRepositoryFilesGetResponse from) {
        return new GitLabProjectRepositoryFilesGetResponseBuilder()
                .fileName(from.fileName())
                .filePath(from.filePath())
                .size(from.size())
                .encoding(from.encoding())
                .content(from.content())
                .contentSha256(from.contentSha256())
                .ref(from.ref())
                .blobId(from.blobId())
                .commitId(from.commitId())
                .lastCommitId(from.lastCommitId())
                .executeFilemode(from.executeFilemode());
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder encoding(final String encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder contentSha256(final String contentSha256) {
        this.contentSha256 = contentSha256;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder blobId(final String blobId) {
        this.blobId = blobId;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder commitId(final String commitId) {
        this.commitId = commitId;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder lastCommitId(final String lastCommitId) {
        this.lastCommitId = lastCommitId;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponseBuilder executeFilemode(final Boolean executeFilemode) {
        this.executeFilemode = executeFilemode;
        return this;
    }

    public GitLabProjectRepositoryFilesGetResponse build() {
        return new GitLabProjectRepositoryFilesGetResponse(fileName, filePath, size, encoding, content, contentSha256, ref, blobId, commitId, lastCommitId, executeFilemode);
    }
}

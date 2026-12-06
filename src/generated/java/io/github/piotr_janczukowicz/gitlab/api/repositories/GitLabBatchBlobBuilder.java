package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBatchBlobBuilder {

    private String path;
    private String ref;
    private Long size;
    private Boolean truncated;
    private String encoding;
    private String content;

    private GitLabBatchBlobBuilder() {}

    public static GitLabBatchBlobBuilder builder() {
        return new GitLabBatchBlobBuilder();
    }

    public static GitLabBatchBlobBuilder builder(final GitLabBatchBlob from) {
        return new GitLabBatchBlobBuilder()
                .path(from.path())
                .ref(from.ref())
                .size(from.size())
                .truncated(from.truncated())
                .encoding(from.encoding())
                .content(from.content());
    }

    public GitLabBatchBlobBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabBatchBlobBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabBatchBlobBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabBatchBlobBuilder truncated(final Boolean truncated) {
        this.truncated = truncated;
        return this;
    }

    public GitLabBatchBlobBuilder encoding(final String encoding) {
        this.encoding = encoding;
        return this;
    }

    public GitLabBatchBlobBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabBatchBlob build() {
        return new GitLabBatchBlob(path, ref, size, truncated, encoding, content);
    }
}

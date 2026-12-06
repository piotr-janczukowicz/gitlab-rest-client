package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMarkdownUploadAdminBuilder {

    private Long id;
    private Long size;
    private String filename;
    private Instant createdAt;
    private GitLabUserSafe uploadedBy;

    private GitLabMarkdownUploadAdminBuilder() {}

    public static GitLabMarkdownUploadAdminBuilder builder() {
        return new GitLabMarkdownUploadAdminBuilder();
    }

    public static GitLabMarkdownUploadAdminBuilder builder(final GitLabMarkdownUploadAdmin from) {
        return new GitLabMarkdownUploadAdminBuilder()
                .id(from.id())
                .size(from.size())
                .filename(from.filename())
                .createdAt(from.createdAt())
                .uploadedBy(from.uploadedBy());
    }

    public GitLabMarkdownUploadAdminBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMarkdownUploadAdminBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabMarkdownUploadAdminBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabMarkdownUploadAdminBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMarkdownUploadAdminBuilder uploadedBy(final GitLabUserSafe uploadedBy) {
        this.uploadedBy = uploadedBy;
        return this;
    }

    public GitLabMarkdownUploadAdmin build() {
        return new GitLabMarkdownUploadAdmin(id, size, filename, createdAt, uploadedBy);
    }
}

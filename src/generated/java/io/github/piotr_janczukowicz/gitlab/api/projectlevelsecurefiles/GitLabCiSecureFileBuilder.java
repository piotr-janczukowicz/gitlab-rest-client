package io.github.piotr_janczukowicz.gitlab.api.projectlevelsecurefiles;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabCiSecureFileBuilder {

    private Long id;
    private String name;
    private String checksum;
    private String checksumAlgorithm;
    private Instant createdAt;
    private Instant expiresAt;
    private Map<String, Object> metadata;
    private String fileExtension;

    private GitLabCiSecureFileBuilder() {}

    public static GitLabCiSecureFileBuilder builder() {
        return new GitLabCiSecureFileBuilder();
    }

    public static GitLabCiSecureFileBuilder builder(final GitLabCiSecureFile from) {
        return new GitLabCiSecureFileBuilder()
                .id(from.id())
                .name(from.name())
                .checksum(from.checksum())
                .checksumAlgorithm(from.checksumAlgorithm())
                .createdAt(from.createdAt())
                .expiresAt(from.expiresAt())
                .metadata(from.metadata())
                .fileExtension(from.fileExtension());
    }

    public GitLabCiSecureFileBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiSecureFileBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiSecureFileBuilder checksum(final String checksum) {
        this.checksum = checksum;
        return this;
    }

    public GitLabCiSecureFileBuilder checksumAlgorithm(final String checksumAlgorithm) {
        this.checksumAlgorithm = checksumAlgorithm;
        return this;
    }

    public GitLabCiSecureFileBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiSecureFileBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabCiSecureFileBuilder metadata(final Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitLabCiSecureFileBuilder fileExtension(final String fileExtension) {
        this.fileExtension = fileExtension;
        return this;
    }

    public GitLabCiSecureFile build() {
        return new GitLabCiSecureFile(id, name, checksum, checksumAlgorithm, createdAt, expiresAt, metadata, fileExtension);
    }
}

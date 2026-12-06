package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackagePipeline;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabPackageFileBuilder {

    private Long id;
    private Long packageId;
    private Instant createdAt;
    private String fileName;
    private Long size;
    private String fileMd5;
    private String fileSha1;
    private String fileSha256;
    private List<GitLabPackagePipeline> pipelines;

    private GitLabPackageFileBuilder() {}

    public static GitLabPackageFileBuilder builder() {
        return new GitLabPackageFileBuilder();
    }

    public static GitLabPackageFileBuilder builder(final GitLabPackageFile from) {
        return new GitLabPackageFileBuilder()
                .id(from.id())
                .packageId(from.packageId())
                .createdAt(from.createdAt())
                .fileName(from.fileName())
                .size(from.size())
                .fileMd5(from.fileMd5())
                .fileSha1(from.fileSha1())
                .fileSha256(from.fileSha256())
                .pipelines(from.pipelines());
    }

    public GitLabPackageFileBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabPackageFileBuilder packageId(final Long packageId) {
        this.packageId = packageId;
        return this;
    }

    public GitLabPackageFileBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabPackageFileBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabPackageFileBuilder size(final Long size) {
        this.size = size;
        return this;
    }

    public GitLabPackageFileBuilder fileMd5(final String fileMd5) {
        this.fileMd5 = fileMd5;
        return this;
    }

    public GitLabPackageFileBuilder fileSha1(final String fileSha1) {
        this.fileSha1 = fileSha1;
        return this;
    }

    public GitLabPackageFileBuilder fileSha256(final String fileSha256) {
        this.fileSha256 = fileSha256;
        return this;
    }

    public GitLabPackageFileBuilder pipelines(final List<GitLabPackagePipeline> pipelines) {
        this.pipelines = pipelines;
        return this;
    }

    public GitLabPackageFile build() {
        return new GitLabPackageFile(id, packageId, createdAt, fileName, size, fileMd5, fileSha1, fileSha256, pipelines);
    }
}

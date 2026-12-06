package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBlobBuilder {

    private String basename;
    private String data;
    private String path;
    private String filename;
    private String id;
    private String ref;
    private Integer startline;
    private Long projectId;
    private Long groupId;

    private GitLabBlobBuilder() {}

    public static GitLabBlobBuilder builder() {
        return new GitLabBlobBuilder();
    }

    public static GitLabBlobBuilder builder(final GitLabBlob from) {
        return new GitLabBlobBuilder()
                .basename(from.basename())
                .data(from.data())
                .path(from.path())
                .filename(from.filename())
                .id(from.id())
                .ref(from.ref())
                .startline(from.startline())
                .projectId(from.projectId())
                .groupId(from.groupId());
    }

    public GitLabBlobBuilder basename(final String basename) {
        this.basename = basename;
        return this;
    }

    public GitLabBlobBuilder data(final String data) {
        this.data = data;
        return this;
    }

    public GitLabBlobBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabBlobBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabBlobBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabBlobBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabBlobBuilder startline(final Integer startline) {
        this.startline = startline;
        return this;
    }

    public GitLabBlobBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabBlobBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabBlob build() {
        return new GitLabBlob(basename, data, path, filename, id, ref, startline, projectId, groupId);
    }
}

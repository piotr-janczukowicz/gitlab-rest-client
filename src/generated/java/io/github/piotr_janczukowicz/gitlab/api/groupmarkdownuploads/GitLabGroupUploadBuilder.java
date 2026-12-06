package io.github.piotr_janczukowicz.gitlab.api.groupmarkdownuploads;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupUploadBuilder {

    private Long id;
    private String alt;
    private String url;
    private String fullPath;
    private String markdown;

    private GitLabGroupUploadBuilder() {}

    public static GitLabGroupUploadBuilder builder() {
        return new GitLabGroupUploadBuilder();
    }

    public static GitLabGroupUploadBuilder builder(final GitLabGroupUpload from) {
        return new GitLabGroupUploadBuilder()
                .id(from.id())
                .alt(from.alt())
                .url(from.url())
                .fullPath(from.fullPath())
                .markdown(from.markdown());
    }

    public GitLabGroupUploadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupUploadBuilder alt(final String alt) {
        this.alt = alt;
        return this;
    }

    public GitLabGroupUploadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabGroupUploadBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabGroupUploadBuilder markdown(final String markdown) {
        this.markdown = markdown;
        return this;
    }

    public GitLabGroupUpload build() {
        return new GitLabGroupUpload(id, alt, url, fullPath, markdown);
    }
}

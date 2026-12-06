package io.github.piotr_janczukowicz.gitlab.api.markdownuploads;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectUploadBuilder {

    private Long id;
    private String alt;
    private String url;
    private String fullPath;
    private String markdown;

    private GitLabProjectUploadBuilder() {}

    public static GitLabProjectUploadBuilder builder() {
        return new GitLabProjectUploadBuilder();
    }

    public static GitLabProjectUploadBuilder builder(final GitLabProjectUpload from) {
        return new GitLabProjectUploadBuilder()
                .id(from.id())
                .alt(from.alt())
                .url(from.url())
                .fullPath(from.fullPath())
                .markdown(from.markdown());
    }

    public GitLabProjectUploadBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectUploadBuilder alt(final String alt) {
        this.alt = alt;
        return this;
    }

    public GitLabProjectUploadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectUploadBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabProjectUploadBuilder markdown(final String markdown) {
        this.markdown = markdown;
        return this;
    }

    public GitLabProjectUpload build() {
        return new GitLabProjectUpload(id, alt, url, fullPath, markdown);
    }
}

package io.github.piotr_janczukowicz.gitlab.api.markdown;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMarkdownCreatePayloadBuilder {

    private String text;
    private Boolean gfm;
    private String project;

    private GitLabMarkdownCreatePayloadBuilder() {}

    public static GitLabMarkdownCreatePayloadBuilder builder() {
        return new GitLabMarkdownCreatePayloadBuilder();
    }

    public static GitLabMarkdownCreatePayloadBuilder builder(final GitLabMarkdownCreatePayload from) {
        return new GitLabMarkdownCreatePayloadBuilder()
                .text(from.text())
                .gfm(from.gfm())
                .project(from.project());
    }

    public GitLabMarkdownCreatePayloadBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitLabMarkdownCreatePayloadBuilder gfm(final Boolean gfm) {
        this.gfm = gfm;
        return this;
    }

    public GitLabMarkdownCreatePayloadBuilder project(final String project) {
        this.project = project;
        return this;
    }

    public GitLabMarkdownCreatePayload build() {
        return new GitLabMarkdownCreatePayload(text, gfm, project);
    }
}

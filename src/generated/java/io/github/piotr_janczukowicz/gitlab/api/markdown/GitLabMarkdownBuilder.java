package io.github.piotr_janczukowicz.gitlab.api.markdown;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMarkdownBuilder {

    private String html;

    private GitLabMarkdownBuilder() {}

    public static GitLabMarkdownBuilder builder() {
        return new GitLabMarkdownBuilder();
    }

    public static GitLabMarkdownBuilder builder(final GitLabMarkdown from) {
        return new GitLabMarkdownBuilder()
                .html(from.html());
    }

    public GitLabMarkdownBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public GitLabMarkdown build() {
        return new GitLabMarkdown(html);
    }
}

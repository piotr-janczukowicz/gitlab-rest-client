package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWikiAttachmentLinkBuilder {

    private String url;
    private String markdown;

    private GitLabWikiAttachmentLinkBuilder() {}

    public static GitLabWikiAttachmentLinkBuilder builder() {
        return new GitLabWikiAttachmentLinkBuilder();
    }

    public static GitLabWikiAttachmentLinkBuilder builder(final GitLabWikiAttachmentLink from) {
        return new GitLabWikiAttachmentLinkBuilder()
                .url(from.url())
                .markdown(from.markdown());
    }

    public GitLabWikiAttachmentLinkBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWikiAttachmentLinkBuilder markdown(final String markdown) {
        this.markdown = markdown;
        return this;
    }

    public GitLabWikiAttachmentLink build() {
        return new GitLabWikiAttachmentLink(url, markdown);
    }
}

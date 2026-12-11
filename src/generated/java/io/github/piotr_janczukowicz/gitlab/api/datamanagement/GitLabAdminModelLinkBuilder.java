package io.github.piotr_janczukowicz.gitlab.api.datamanagement;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAdminModelLinkBuilder {

    private String type;
    private String text;
    private String link;

    private GitLabAdminModelLinkBuilder() {}

    public static GitLabAdminModelLinkBuilder builder() {
        return new GitLabAdminModelLinkBuilder();
    }

    public static GitLabAdminModelLinkBuilder builder(final GitLabAdminModelLink from) {
        return new GitLabAdminModelLinkBuilder()
                .type(from.type())
                .text(from.text())
                .link(from.link());
    }

    public GitLabAdminModelLinkBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitLabAdminModelLinkBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitLabAdminModelLinkBuilder link(final String link) {
        this.link = link;
        return this;
    }

    public GitLabAdminModelLink build() {
        return new GitLabAdminModelLink(type, text, link);
    }
}

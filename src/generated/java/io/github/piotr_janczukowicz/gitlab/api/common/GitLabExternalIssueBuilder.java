package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabExternalIssueBuilder {

    private String title;
    private String id;

    private GitLabExternalIssueBuilder() {}

    public static GitLabExternalIssueBuilder builder() {
        return new GitLabExternalIssueBuilder();
    }

    public static GitLabExternalIssueBuilder builder(final GitLabExternalIssue from) {
        return new GitLabExternalIssueBuilder()
                .title(from.title())
                .id(from.id());
    }

    public GitLabExternalIssueBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabExternalIssueBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabExternalIssue build() {
        return new GitLabExternalIssue(title, id);
    }
}

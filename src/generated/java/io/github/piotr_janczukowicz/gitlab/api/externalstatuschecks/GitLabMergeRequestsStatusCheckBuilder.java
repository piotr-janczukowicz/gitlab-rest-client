package io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestsStatusCheckBuilder {

    private Long id;
    private String name;
    private String externalUrl;
    private String status;

    private GitLabMergeRequestsStatusCheckBuilder() {}

    public static GitLabMergeRequestsStatusCheckBuilder builder() {
        return new GitLabMergeRequestsStatusCheckBuilder();
    }

    public static GitLabMergeRequestsStatusCheckBuilder builder(final GitLabMergeRequestsStatusCheck from) {
        return new GitLabMergeRequestsStatusCheckBuilder()
                .id(from.id())
                .name(from.name())
                .externalUrl(from.externalUrl())
                .status(from.status());
    }

    public GitLabMergeRequestsStatusCheckBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestsStatusCheckBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMergeRequestsStatusCheckBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabMergeRequestsStatusCheckBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabMergeRequestsStatusCheck build() {
        return new GitLabMergeRequestsStatusCheck(id, name, externalUrl, status);
    }
}

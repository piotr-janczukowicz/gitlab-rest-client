package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder {

    private Long id;
    private String name;
    private String externalUrl;

    private GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder() {}

    public static GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder builder() {
        return new GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder();
    }

    public static GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder builder(final GitLabMergeRequestsStatusCheckResponseExternalStatusCheck from) {
        return new GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder()
                .id(from.id())
                .name(from.name())
                .externalUrl(from.externalUrl());
    }

    public GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder externalUrl(final String externalUrl) {
        this.externalUrl = externalUrl;
        return this;
    }

    public GitLabMergeRequestsStatusCheckResponseExternalStatusCheck build() {
        return new GitLabMergeRequestsStatusCheckResponseExternalStatusCheck(id, name, externalUrl);
    }
}

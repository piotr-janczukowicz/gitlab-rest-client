package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiPipelineMergeRequestBuilder {

    private Long iid;
    private String title;
    private String webUrl;

    private GitLabCiPipelineMergeRequestBuilder() {}

    public static GitLabCiPipelineMergeRequestBuilder builder() {
        return new GitLabCiPipelineMergeRequestBuilder();
    }

    public static GitLabCiPipelineMergeRequestBuilder builder(final GitLabCiPipelineMergeRequest from) {
        return new GitLabCiPipelineMergeRequestBuilder()
                .iid(from.iid())
                .title(from.title())
                .webUrl(from.webUrl());
    }

    public GitLabCiPipelineMergeRequestBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabCiPipelineMergeRequestBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCiPipelineMergeRequestBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabCiPipelineMergeRequest build() {
        return new GitLabCiPipelineMergeRequest(iid, title, webUrl);
    }
}

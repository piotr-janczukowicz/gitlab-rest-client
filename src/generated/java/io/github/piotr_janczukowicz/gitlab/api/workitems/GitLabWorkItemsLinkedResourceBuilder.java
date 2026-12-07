package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsLinkedResourceBuilder {

    private String url;

    private GitLabWorkItemsLinkedResourceBuilder() {}

    public static GitLabWorkItemsLinkedResourceBuilder builder() {
        return new GitLabWorkItemsLinkedResourceBuilder();
    }

    public static GitLabWorkItemsLinkedResourceBuilder builder(final GitLabWorkItemsLinkedResource from) {
        return new GitLabWorkItemsLinkedResourceBuilder()
                .url(from.url());
    }

    public GitLabWorkItemsLinkedResourceBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWorkItemsLinkedResource build() {
        return new GitLabWorkItemsLinkedResource(url);
    }
}

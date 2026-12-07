package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestBasic;

@Generated
public final class GitLabWorkItemsFeaturesClosingMergeRequestBuilder {

    private Long id;
    private Boolean fromMrDescription;
    private GitLabMergeRequestBasic mergeRequest;

    private GitLabWorkItemsFeaturesClosingMergeRequestBuilder() {}

    public static GitLabWorkItemsFeaturesClosingMergeRequestBuilder builder() {
        return new GitLabWorkItemsFeaturesClosingMergeRequestBuilder();
    }

    public static GitLabWorkItemsFeaturesClosingMergeRequestBuilder builder(final GitLabWorkItemsFeaturesClosingMergeRequest from) {
        return new GitLabWorkItemsFeaturesClosingMergeRequestBuilder()
                .id(from.id())
                .fromMrDescription(from.fromMrDescription())
                .mergeRequest(from.mergeRequest());
    }

    public GitLabWorkItemsFeaturesClosingMergeRequestBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWorkItemsFeaturesClosingMergeRequestBuilder fromMrDescription(final Boolean fromMrDescription) {
        this.fromMrDescription = fromMrDescription;
        return this;
    }

    public GitLabWorkItemsFeaturesClosingMergeRequestBuilder mergeRequest(final GitLabMergeRequestBasic mergeRequest) {
        this.mergeRequest = mergeRequest;
        return this;
    }

    public GitLabWorkItemsFeaturesClosingMergeRequest build() {
        return new GitLabWorkItemsFeaturesClosingMergeRequest(id, fromMrDescription, mergeRequest);
    }
}

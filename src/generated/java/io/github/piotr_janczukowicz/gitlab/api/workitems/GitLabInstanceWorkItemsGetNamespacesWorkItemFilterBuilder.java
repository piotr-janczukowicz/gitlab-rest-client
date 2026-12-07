package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder {

    private String fields;
    private String features;

    private GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder() {}

    public static GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder builder() {
        return new GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder();
    }

    public static GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder builder(final GitLabInstanceWorkItemsGetNamespacesWorkItemFilter from) {
        return new GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder()
                .fields(from.fields())
                .features(from.features());
    }

    public GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabInstanceWorkItemsGetNamespacesWorkItemFilter build() {
        return new GitLabInstanceWorkItemsGetNamespacesWorkItemFilter(fields, features);
    }
}

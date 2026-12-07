package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsGetWorkItemFilterBuilder {

    private String fields;
    private String features;

    private GitLabProjectWorkItemsGetWorkItemFilterBuilder() {}

    public static GitLabProjectWorkItemsGetWorkItemFilterBuilder builder() {
        return new GitLabProjectWorkItemsGetWorkItemFilterBuilder();
    }

    public static GitLabProjectWorkItemsGetWorkItemFilterBuilder builder(final GitLabProjectWorkItemsGetWorkItemFilter from) {
        return new GitLabProjectWorkItemsGetWorkItemFilterBuilder()
                .fields(from.fields())
                .features(from.features());
    }

    public GitLabProjectWorkItemsGetWorkItemFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabProjectWorkItemsGetWorkItemFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabProjectWorkItemsGetWorkItemFilter build() {
        return new GitLabProjectWorkItemsGetWorkItemFilter(fields, features);
    }
}

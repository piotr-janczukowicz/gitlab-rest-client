package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsGetWorkItemFilterBuilder {

    private String fields;
    private String features;

    private GitLabGroupWorkItemsGetWorkItemFilterBuilder() {}

    public static GitLabGroupWorkItemsGetWorkItemFilterBuilder builder() {
        return new GitLabGroupWorkItemsGetWorkItemFilterBuilder();
    }

    public static GitLabGroupWorkItemsGetWorkItemFilterBuilder builder(final GitLabGroupWorkItemsGetWorkItemFilter from) {
        return new GitLabGroupWorkItemsGetWorkItemFilterBuilder()
                .fields(from.fields())
                .features(from.features());
    }

    public GitLabGroupWorkItemsGetWorkItemFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabGroupWorkItemsGetWorkItemFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabGroupWorkItemsGetWorkItemFilter build() {
        return new GitLabGroupWorkItemsGetWorkItemFilter(fields, features);
    }
}

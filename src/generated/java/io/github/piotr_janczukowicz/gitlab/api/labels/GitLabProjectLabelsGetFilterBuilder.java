package io.github.piotr_janczukowicz.gitlab.api.labels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLabelsGetFilterBuilder {

    private Boolean includeAncestorGroups;

    private GitLabProjectLabelsGetFilterBuilder() {}

    public static GitLabProjectLabelsGetFilterBuilder builder() {
        return new GitLabProjectLabelsGetFilterBuilder();
    }

    public static GitLabProjectLabelsGetFilterBuilder builder(final GitLabProjectLabelsGetFilter from) {
        return new GitLabProjectLabelsGetFilterBuilder()
                .includeAncestorGroups(from.includeAncestorGroups());
    }

    public GitLabProjectLabelsGetFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabProjectLabelsGetFilter build() {
        return new GitLabProjectLabelsGetFilter(includeAncestorGroups);
    }
}

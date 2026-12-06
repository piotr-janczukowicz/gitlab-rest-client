package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupLabelsDeleteFilterBuilder {

    private String name;

    private GitLabGroupLabelsDeleteFilterBuilder() {}

    public static GitLabGroupLabelsDeleteFilterBuilder builder() {
        return new GitLabGroupLabelsDeleteFilterBuilder();
    }

    public static GitLabGroupLabelsDeleteFilterBuilder builder(final GitLabGroupLabelsDeleteFilter from) {
        return new GitLabGroupLabelsDeleteFilterBuilder()
                .name(from.name());
    }

    public GitLabGroupLabelsDeleteFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupLabelsDeleteFilter build() {
        return new GitLabGroupLabelsDeleteFilter(name);
    }
}

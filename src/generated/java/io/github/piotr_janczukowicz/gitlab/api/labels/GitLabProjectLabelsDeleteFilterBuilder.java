package io.github.piotr_janczukowicz.gitlab.api.labels;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectLabelsDeleteFilterBuilder {

    private Long labelId;
    private String name;

    private GitLabProjectLabelsDeleteFilterBuilder() {}

    public static GitLabProjectLabelsDeleteFilterBuilder builder() {
        return new GitLabProjectLabelsDeleteFilterBuilder();
    }

    public static GitLabProjectLabelsDeleteFilterBuilder builder(final GitLabProjectLabelsDeleteFilter from) {
        return new GitLabProjectLabelsDeleteFilterBuilder()
                .labelId(from.labelId())
                .name(from.name());
    }

    public GitLabProjectLabelsDeleteFilterBuilder labelId(final Long labelId) {
        this.labelId = labelId;
        return this;
    }

    public GitLabProjectLabelsDeleteFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectLabelsDeleteFilter build() {
        return new GitLabProjectLabelsDeleteFilter(labelId, name);
    }
}

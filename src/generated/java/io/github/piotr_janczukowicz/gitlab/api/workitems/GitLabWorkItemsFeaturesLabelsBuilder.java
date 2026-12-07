package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabWorkItemsFeaturesLabelsBuilder {

    private Boolean allowsScopedLabels;
    private List<GitLabWorkItemsLabel> labels;

    private GitLabWorkItemsFeaturesLabelsBuilder() {}

    public static GitLabWorkItemsFeaturesLabelsBuilder builder() {
        return new GitLabWorkItemsFeaturesLabelsBuilder();
    }

    public static GitLabWorkItemsFeaturesLabelsBuilder builder(final GitLabWorkItemsFeaturesLabels from) {
        return new GitLabWorkItemsFeaturesLabelsBuilder()
                .allowsScopedLabels(from.allowsScopedLabels())
                .labels(from.labels());
    }

    public GitLabWorkItemsFeaturesLabelsBuilder allowsScopedLabels(final Boolean allowsScopedLabels) {
        this.allowsScopedLabels = allowsScopedLabels;
        return this;
    }

    public GitLabWorkItemsFeaturesLabelsBuilder labels(final List<GitLabWorkItemsLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWorkItemsFeaturesLabels build() {
        return new GitLabWorkItemsFeaturesLabels(allowsScopedLabels, labels);
    }
}

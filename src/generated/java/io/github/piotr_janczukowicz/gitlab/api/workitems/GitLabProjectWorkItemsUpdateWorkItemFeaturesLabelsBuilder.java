package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesLabelsBuilder {

    private List<Long> addLabelIds;
    private List<Long> removeLabelIds;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesLabelsBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesLabelsBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesLabelsBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesLabelsBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesLabels from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesLabelsBuilder()
                .addLabelIds(from.addLabelIds())
                .removeLabelIds(from.removeLabelIds());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesLabelsBuilder addLabelIds(final List<Long> addLabelIds) {
        this.addLabelIds = addLabelIds;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesLabelsBuilder removeLabelIds(final List<Long> removeLabelIds) {
        this.removeLabelIds = removeLabelIds;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesLabels build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesLabels(addLabelIds, removeLabelIds);
    }
}

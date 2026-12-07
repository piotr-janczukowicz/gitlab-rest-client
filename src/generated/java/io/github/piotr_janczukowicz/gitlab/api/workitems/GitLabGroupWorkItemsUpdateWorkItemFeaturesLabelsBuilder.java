package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesLabelsBuilder {

    private List<Long> addLabelIds;
    private List<Long> removeLabelIds;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesLabelsBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesLabelsBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesLabelsBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesLabelsBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesLabels from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesLabelsBuilder()
                .addLabelIds(from.addLabelIds())
                .removeLabelIds(from.removeLabelIds());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesLabelsBuilder addLabelIds(final List<Long> addLabelIds) {
        this.addLabelIds = addLabelIds;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesLabelsBuilder removeLabelIds(final List<Long> removeLabelIds) {
        this.removeLabelIds = removeLabelIds;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesLabels build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesLabels(addLabelIds, removeLabelIds);
    }
}

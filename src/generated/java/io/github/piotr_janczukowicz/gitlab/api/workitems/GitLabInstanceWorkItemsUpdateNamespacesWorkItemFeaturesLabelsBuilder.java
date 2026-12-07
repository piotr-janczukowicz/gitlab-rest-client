package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsBuilder {

    private List<Long> addLabelIds;
    private List<Long> removeLabelIds;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsBuilder()
                .addLabelIds(from.addLabelIds())
                .removeLabelIds(from.removeLabelIds());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsBuilder addLabelIds(final List<Long> addLabelIds) {
        this.addLabelIds = addLabelIds;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsBuilder removeLabelIds(final List<Long> removeLabelIds) {
        this.removeLabelIds = removeLabelIds;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels(addLabelIds, removeLabelIds);
    }
}
